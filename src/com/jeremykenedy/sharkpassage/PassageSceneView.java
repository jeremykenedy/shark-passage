package com.jeremykenedy.sharkpassage;

import android.content.Context;
import android.content.SharedPreferences;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;
import android.os.SystemClock;
import android.preference.PreferenceManager;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.Random;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

public final class PassageSceneView extends GLSurfaceView implements GLSurfaceView.Renderer {
  private final PassageOptions options;
  private final FloatBuffer body, quad;
  private final int count;
  private final float[] projection = new float[16],
      view = new float[16],
      camera = new float[16],
      model = new float[16];
  private int ocean, animal;
  private final float[] pose = new float[4];
  private float aspect = 1.7778f;
  private volatile boolean active;
  private long started, next;
  private final Runnable tick =
      new Runnable() {
        @Override
        public void run() {
          if (!active) return;
          requestRender();
          long now = SystemClock.uptimeMillis();
          next = Math.max(now, next) + 1000 / options.frameRate;
          postDelayed(this, Math.max(1, next - now));
        }
      };

  public PassageSceneView(Context context) {
    super(context);
    SharedPreferences prefs = PreferenceManager.getDefaultSharedPreferences(context);
    String[] values = new String[PassageOptions.SCHEMA.length];
    for (int i = 0; i < values.length; i++)
      values[i] = prefs.getString(PassageOptions.SCHEMA[i][0], PassageOptions.SCHEMA[i][2]);
    options = new PassageOptions(values, new Random(), prefs.getBoolean("randomize_all", false));
    float[] points = new SharkMesh(options.scene, options.detail).vertices;
    count = points.length / 8;
    body = buffer(points);
    quad = buffer(new float[] {-1, -1, 1, -1, -1, 1, 1, 1});
    setEGLContextClientVersion(2);
    setPreserveEGLContextOnPause(true);
    setRenderer(this);
    setRenderMode(RENDERMODE_WHEN_DIRTY);
  }

  private static FloatBuffer buffer(float[] data) {
    FloatBuffer result =
        ByteBuffer.allocateDirect(data.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
    result.put(data).position(0);
    return result;
  }

  public void start() {
    if (active) return;
    active = true;
    started = SystemClock.uptimeMillis();
    next = started;
    onResume();
    post(tick);
  }

  public void stop() {
    if (!active) return;
    active = false;
    removeCallbacks(tick);
    onPause();
  }

  public void release() {
    stop();
  }

  private String asset(String name) {
    try (java.io.InputStream in = getContext().getAssets().open(name)) {
      java.io.ByteArrayOutputStream out = new java.io.ByteArrayOutputStream();
      byte[] block = new byte[4096];
      int n;
      while ((n = in.read(block)) != -1) out.write(block, 0, n);
      return out.toString("UTF-8");
    } catch (java.io.IOException failed) {
      throw new IllegalStateException(name, failed);
    }
  }

  private static int shader(int kind, String source) {
    int id = GLES20.glCreateShader(kind);
    GLES20.glShaderSource(id, source);
    GLES20.glCompileShader(id);
    int[] status = new int[1];
    GLES20.glGetShaderiv(id, GLES20.GL_COMPILE_STATUS, status, 0);
    if (status[0] == 0) throw new IllegalStateException(GLES20.glGetShaderInfoLog(id));
    return id;
  }

  private static int program(String vertex, String fragment) {
    int v = shader(GLES20.GL_VERTEX_SHADER, vertex),
        f = shader(GLES20.GL_FRAGMENT_SHADER, fragment),
        p = GLES20.glCreateProgram();
    GLES20.glAttachShader(p, v);
    GLES20.glAttachShader(p, f);
    GLES20.glLinkProgram(p);
    int[] status = new int[1];
    GLES20.glGetProgramiv(p, GLES20.GL_LINK_STATUS, status, 0);
    if (status[0] == 0) throw new IllegalStateException(GLES20.glGetProgramInfoLog(p));
    GLES20.glDeleteShader(v);
    GLES20.glDeleteShader(f);
    return p;
  }

  @Override
  public void onSurfaceCreated(GL10 gl, EGLConfig config) {
    ocean =
        program(
            "attribute vec2 position;varying vec2 uv;void"
                + " main(){uv=position*.5+.5;gl_Position=vec4(position,0.,1.);}",
            asset("ocean.frag"));
    animal = program(asset("shark.vert"), asset("shark.frag"));
  }

  @Override
  public void onSurfaceChanged(GL10 gl, int w, int h) {
    GLES20.glViewport(0, 0, w, h);
    aspect = w / (float) Math.max(1, h);
    Matrix.perspectiveM(projection, 0, 43, aspect, .1f, 80);
  }

  private static void uniform(int p, String key, float value) {
    GLES20.glUniform1f(GLES20.glGetUniformLocation(p, key), value);
  }

  private void attribute(int p, String name, int size, int offset) {
    int id = GLES20.glGetAttribLocation(p, name);
    body.position(offset);
    GLES20.glEnableVertexAttribArray(id);
    GLES20.glVertexAttribPointer(id, size, GLES20.GL_FLOAT, false, 32, body);
  }

  @Override
  public void onDrawFrame(GL10 gl) {
    GLES20.glClearColor(0, .03f, .06f, 1);
    GLES20.glClear(GLES20.GL_COLOR_BUFFER_BIT | GLES20.GL_DEPTH_BUFFER_BIT);
    if (!active) return;
    float t = (SystemClock.uptimeMillis() - started) / 1000f * options.speed;
    GLES20.glDisable(GLES20.GL_DEPTH_TEST);
    GLES20.glUseProgram(ocean);
    uniform(ocean, "time", t);
    uniform(ocean, "aspect", aspect);
    uniform(ocean, "brightness", options.brightness);
    uniform(ocean, "water", options.water);
    uniform(ocean, "rays", options.rays);
    uniform(ocean, "particles", options.particles);
    uniform(ocean, "shade", options.shade);
    int position = GLES20.glGetAttribLocation(ocean, "position");
    quad.position(0);
    GLES20.glEnableVertexAttribArray(position);
    GLES20.glVertexAttribPointer(position, 2, GLES20.GL_FLOAT, false, 0, quad);
    GLES20.glDrawArrays(GLES20.GL_TRIANGLE_STRIP, 0, 4);
    GLES20.glDisableVertexAttribArray(position);
    float drift = options.camera == 0 ? 0 : (float) Math.sin(t * .05) * .45f;
    float orbit = options.camera == 2 ? (float) Math.sin(t * .04) * 1.2f : 0;
    Matrix.setLookAtM(view, 0, orbit, drift, 13 / options.zoom, 0, 0, -2, 0, 1, 0);
    Matrix.multiplyMM(camera, 0, projection, 0, view, 0);
    GLES20.glEnable(GLES20.GL_DEPTH_TEST);
    GLES20.glUseProgram(animal);
    GLES20.glUniformMatrix4fv(
        GLES20.glGetUniformLocation(animal, "viewProjection"), 1, false, camera, 0);
    uniform(animal, "time", t);
    uniform(animal, "species", options.scene);
    uniform(animal, "brightness", options.brightness);
    attribute(animal, "point", 3, 0);
    attribute(animal, "normal", 3, 3);
    attribute(animal, "material", 2, 6);
    for (int i = options.count - 1; i >= 0; i--) {
      float phase = i * 2.39996f, scale = options.size * (i == 0 ? 1.35f : .66f + .11f * (i % 3));
      SharkMotion.pose(t, i, options.current, pose);
      Matrix.setIdentityM(model, 0);
      Matrix.translateM(model, 0, pose[0], pose[1], pose[2]);
      Matrix.rotateM(model, 0, pose[3], 0, 1, 0);
      Matrix.rotateM(model, 0, options.scene == 0 ? 3 : -2, 0, 0, 1);
      Matrix.scaleM(model, 0, scale, scale, scale);
      GLES20.glUniformMatrix4fv(GLES20.glGetUniformLocation(animal, "model"), 1, false, model, 0);
      uniform(animal, "phase", phase);
      GLES20.glDrawArrays(GLES20.GL_TRIANGLES, 0, count);
    }
    for (String name : new String[] {"point", "normal", "material"})
      GLES20.glDisableVertexAttribArray(GLES20.glGetAttribLocation(animal, name));
  }
}
