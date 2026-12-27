package com.jeremykenedy.sharkpassage;

import java.util.ArrayList;

/** Closed body and curved, thick fins. Coordinates are metres along the spine. */
final class SharkMesh {
  final float[] vertices;
  private final ArrayList<Float> mesh = new ArrayList<>();

  SharkMesh(int species, int detail) {
    int rings = detail * 2;
    for (int x = 0; x < rings; x++) {
      for (int a = 0; a < detail; a++) {
        float[] p = body(x / (float) rings, a / (float) detail, species);
        float[] q = body((x + 1f) / rings, a / (float) detail, species);
        float[] r = body((x + 1f) / rings, (a + 1f) / detail, species);
        float[] s = body(x / (float) rings, (a + 1f) / detail, species);
        triangle(p, q, r, 1);
        triangle(p, r, s, 1);
      }
    }
    fin(
        new float[] {-.1f, .04f, .41f},
        new float[] {-1.42f, -.32f, 1.94f},
        new float[] {-1.26f, -.1f, .22f},
        detail);
    fin(
        new float[] {-.1f, .04f, -.41f},
        new float[] {-1.42f, -.32f, -1.94f},
        new float[] {-1.26f, -.1f, -.22f},
        detail);
    fin(
        new float[] {-.05f, .54f, 0},
        new float[] {-.62f, 1.72f, 0},
        new float[] {-1.1f, .29f, 0},
        detail);
    fin(
        new float[] {-2.2f, .06f, 0},
        new float[] {-2.55f, .59f, 0},
        new float[] {-2.65f, .03f, 0},
        detail / 2);
    fin(
        new float[] {-1.65f, -.12f, .13f},
        new float[] {-2.1f, -.35f, .7f},
        new float[] {-2.32f, -.03f, .05f},
        detail / 2);
    fin(
        new float[] {-1.65f, -.12f, -.13f},
        new float[] {-2.1f, -.35f, -.7f},
        new float[] {-2.32f, -.03f, -.05f},
        detail / 2);
    fin(
        new float[] {-2.70f, 0, 0},
        new float[] {-3.65f, 1.58f, 0},
        new float[] {-3.42f, .18f, 0},
        detail);
    fin(
        new float[] {-2.70f, 0, 0},
        new float[] {-3.57f, -1.1f, 0},
        new float[] {-3.42f, -.1f, 0},
        detail);
    vertices = new float[mesh.size()];
    for (int i = 0; i < vertices.length; i++) vertices[i] = mesh.get(i);
    mesh.clear();
  }

  private static float[] body(float u, float v, int species) {
    float x = -3 + 5.72f * u;
    float[] control =
        species == 3
            ? new float[] {.06f, .11f, .23f, .45f, .67f, .73f, .67f, .47f, .24f, .006f}
            : new float[] {.08f, .13f, .31f, .49f, .66f, .73f, .73f, .67f, .48f, .04f};
    float scaled = u * (control.length - 1);
    int at = Math.min(control.length - 2, (int) scaled);
    float f = scaled - at;
    f = f * f * (3 - 2 * f);
    float radius = control[at] + (control[at + 1] - control[at]) * f;
    if (species == 3 && x > 2.25f) {
      float cap = (x - 2.25f) / .47f;
      x = 2.25f + .24f * cap;
      radius = .19f * (float) Math.sqrt(Math.max(0, 1 - cap * cap));
    }
    float angle = v * (float) Math.PI * 2;
    float y = (float) Math.cos(angle) * radius * .88f;
    float z = (float) Math.sin(angle) * radius * .72f;
    if (species == 1 && x > 2) z *= 1 + 6 * Math.sin((x - 2) / .72 * Math.PI);
    if (species == 0) {
      y *= 1.12f;
      z *= 1.12f;
    }
    return new float[] {x, y, z};
  }

  private void fin(float[] root, float[] tip, float[] rear, int detail) {
    for (int side = -1; side <= 1; side += 2) {
      for (int i = 0; i < detail; i++) {
        float a = i / (float) detail, b = (i + 1f) / detail;
        float[] p = finPoint(root, tip, rear, a, 0, side);
        float[] q = finPoint(root, tip, rear, b, 0, side);
        float[] r = finPoint(root, tip, rear, b, 1, side);
        float[] s = finPoint(root, tip, rear, a, 1, side);
        triangle(p, q, r, 0);
        triangle(p, r, s, 0);
      }
    }
  }

  private static float[] finPoint(
      float[] root, float[] tip, float[] rear, float length, float edge, int side) {
    float[] p = new float[3];
    float sweep = length * length;
    for (int i = 0; i < 3; i++) {
      float base = root[i] + (rear[i] - root[i]) * edge;
      p[i] = base * (1 - length) + tip[i] * length;
    }
    p[0] -= .2f * (float) Math.sin(length * Math.PI) * (1 - edge);
    float thickness = .055f * (1 - sweep) * side;
    if (Math.abs(tip[2]) > .6f) p[1] += thickness;
    else p[2] += thickness;
    return p;
  }

  private void triangle(float[] p, float[] q, float[] r, float body) {
    float ux = q[0] - p[0], uy = q[1] - p[1], uz = q[2] - p[2];
    float vx = r[0] - p[0], vy = r[1] - p[1], vz = r[2] - p[2];
    float nx = uy * vz - uz * vy, ny = uz * vx - ux * vz, nz = ux * vy - uy * vx;
    float norm = (float) Math.sqrt(nx * nx + ny * ny + nz * nz);
    if (norm < .000001f) return;
    for (float[] point : new float[][] {p, q, r}) {
      for (float c : point) mesh.add(c);
      if (body == 1) {
        float n = (float) Math.sqrt(point[1] * point[1] + point[2] * point[2]);
        float forward =
            point[0] > 1f
                ? (point[0] - 1f) * 1.45f
                : point[0] < -1.5f ? (point[0] + 1.5f) * 1.3f : 0;
        mesh.add(forward);
        mesh.add(point[1] / Math.max(.01f, n));
        mesh.add(point[2] / Math.max(.01f, n));
      } else {
        mesh.add(nx / norm);
        mesh.add(ny / norm);
        mesh.add(nz / norm);
      }
      mesh.add(body);
      mesh.add(0f);
    }
  }
}
