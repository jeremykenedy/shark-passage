package com.jeremykenedy.sharkpassage;

final class SharkMotion {
  static void pose(float time, int index, float current, float[] result) {
    float phase = index * 2.39996f;
    float travel = time * (.018f + .004f * index) * (1 + current) + phase;
    result[0] = (float) Math.sin(travel) * 5.2f;
    result[1] =
        (float) Math.sin(time * .09 + phase) * (.35f + .1f * index)
            + (index == 0 ? 0 : (index % 2 == 0 ? 2.7f : -2.7f));
    result[2] = -index * 2.6f - (float) (1 - Math.cos(travel)) * 1.3f;
    result[3] = (float) Math.toDegrees(Math.atan2(1.3 * Math.sin(travel), 5.2 * Math.cos(travel)));
  }
}
