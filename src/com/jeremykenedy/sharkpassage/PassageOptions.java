package com.jeremykenedy.sharkpassage;

import java.util.Random;

public final class PassageOptions {
  public static final String[][] SCHEMA = {
    {"scene", "Scene", "whale", "whale", "hammerhead", "reef", "great_white"},
    {"framing", "Framing", "wide", "wide", "closer", "detail"},
    {"speed", "Playback speed", "natural", "slow", "gentle", "natural", "swift"},
    {"brightness", "Brightness", "standard", "night", "low", "standard", "bright"},
    {"water", "Water color", "clear", "clear", "lagoon", "indigo"},
    {"edge", "Edge shade", "soft", "off", "soft", "cinema"},
    {"population", "Shark count", "pair", "solo", "pair", "school"},
    {"size", "Animal size", "natural", "small", "natural", "large"},
    {"current", "Swimming current", "gentle", "still", "gentle", "brisk"},
    {"rays", "Sun shafts", "soft", "off", "soft", "bright"},
    {"plankton", "Suspended particles", "low", "off", "low", "high"},
    {"camera", "Camera movement", "drift", "fixed", "drift", "orbit"},
    {"quality", "Mesh detail", "high", "balanced", "high"},
    {"frame_rate", "Frame rate", "30", "24", "30", "60"}
  };
  public final int scene, water, count, particles, detail, frameRate, camera;
  public final float size, current, rays;
  public final float speed, brightness, zoom, shade;

  public PassageOptions(String[] values, Random random, boolean randomize) {
    int[] choice = new int[SCHEMA.length];
    for (int i = 0; i < choice.length; i++)
      choice[i] = index(i, randomize ? "random" : values[i], random);
    scene = choice[0];
    water = choice[4];
    zoom = new float[] {1f, 1.09f, 1.19f}[choice[1]];
    speed = new float[] {.6f, .8f, 1f, 1.1f}[choice[2]];
    brightness = new float[] {.45f, .72f, 1f, 1.12f}[choice[3]];
    shade = new float[] {0f, .18f, .52f}[choice[5]];
    count = new int[] {1, 2, 4}[choice[6]];
    size = new float[] {.7f, 1f, 1.3f}[choice[7]];
    current = new float[] {0f, .35f, .8f}[choice[8]];
    rays = new float[] {0f, .45f, 1f}[choice[9]];
    particles = new int[] {0, 35, 80}[choice[10]];
    camera = choice[11];
    detail = new int[] {20, 32}[choice[12]];
    frameRate = new int[] {24, 30, 60}[choice[13]];
  }

  private static int index(int row, String value, Random random) {
    String[] spec = SCHEMA[row];
    if ("random".equals(value)) return random.nextInt(spec.length - 3);
    for (int i = 3; i < spec.length; i++) if (spec[i].equals(value)) return i - 3;
    return java.util.Arrays.asList(spec).subList(3, spec.length).indexOf(spec[2]);
  }

  public static int row(String key) {
    for (int i = 0; i < SCHEMA.length; i++) if (SCHEMA[i][0].equals(key)) return i;
    return -1;
  }

  public static boolean supported(String key, String value) {
    if ("randomize_all".equals(key)) return "true".equals(value) || "false".equals(value);
    int row = row(key);
    if (row < 0 || value == null) return false;
    if ("random".equals(value)) return true;
    for (int i = 3; i < SCHEMA[row].length; i++) if (SCHEMA[row][i].equals(value)) return true;
    return false;
  }
}
