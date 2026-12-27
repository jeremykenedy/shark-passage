package com.jeremykenedy.sharkpassage;

import java.util.Arrays;
import java.util.Random;

public final class PassageTest {
  private static void check(boolean condition) {
    if (!condition) throw new AssertionError();
  }

  public static void main(String[] args) {
    String[] values = new String[PassageOptions.SCHEMA.length];
    for (int row = 0; row < values.length; row++) values[row] = PassageOptions.SCHEMA[row][2];
    PassageOptions defaults = new PassageOptions(values, new Random(1), false);
    check(
        defaults.scene == 0
            && defaults.water == 0
            && defaults.zoom == 1
            && defaults.speed == 1
            && defaults.brightness == 1);
    check(!PassageOptions.supported(null, "random"));
    check(!PassageOptions.supported("scene", null));
    check(!PassageOptions.supported("scene", "invalid"));
    check(!PassageOptions.supported("randomize_all", "random"));
    check(PassageOptions.supported("randomize_all", "true"));
    check(PassageOptions.supported("randomize_all", "false"));
    for (int row = 0; row < values.length; row++) {
      String[] spec = PassageOptions.SCHEMA[row];
      check(PassageOptions.row(spec[0]) == row);
      for (int option = 3; option < spec.length; option++) {
        values[row] = spec[option];
        check(PassageOptions.supported(spec[0], values[row]));
        PassageOptions resolved = new PassageOptions(values, new Random(1), false);
        check(resolved.speed > 0 && resolved.brightness > 0);
      }
      values[row] = null;
      PassageOptions fallback = new PassageOptions(values, new Random(1), false);
      check(fallback.speed > 0);
      values[row] = spec[2];
      check(PassageOptions.supported(spec[0], "random"));
    }
    Arrays.fill(values, "random");

    values[0] = "reef";
    values[1] = "detail";
    values[3] = "night";
    values[5] = "off";
    PassageOptions custom = new PassageOptions(values, new Random(0), false);
    check(custom.scene == 2 && custom.shade == 0 && custom.brightness < .5 && custom.zoom > 1);
    values[0] = "random";
    values[2] = "random";
    boolean slow = false, fast = false;
    for (int seed = 0; seed < 100; seed++) {
      PassageOptions opts = new PassageOptions(values, new Random(seed * 73), seed % 2 == 0);
      check(opts.scene >= 0 && opts.scene <= 3 && opts.zoom >= 1 && opts.shade >= 0);
      slow |= opts.speed < 1;
      fast |= opts.speed > 1;
    }
    check(slow && fast);
    for (int species = 0; species < 4; species++) {
      float[] geometry = new SharkMesh(species, 20).vertices;
      check(geometry.length > 10000 && geometry.length % 24 == 0);
      for (float coordinate : geometry) check(Float.isFinite(coordinate));
    }
    float[] a = new float[4], b = new float[4], c = new float[4];
    SharkMotion.pose(0, 0, .35f, a);
    SharkMotion.pose(1, 0, .35f, b);
    SharkMotion.pose(1, 1, .35f, c);
    check(Math.abs(a[0] - b[0]) > .01 && b[0] != c[0]);
    for (int time = 0; time < 100000; time += 197) {
      SharkMotion.pose(time, 3, .8f, a);
      SharkMotion.pose(time + .01f, 3, .8f, b);
      check(Math.abs(a[0]) <= 5.2f && Math.abs(a[0] - b[0]) < .01);
      for (float coordinate : a) check(Float.isFinite(coordinate));
    }
    values[0] = "great_white";
    check(new PassageOptions(values, new Random(1), false).scene == 3);
    values[0] = "invalid";
    check(new PassageOptions(values, new Random(5), false).scene == 0);
  }
}
