package com.pricing;

/** TEST file for a live check of the reviewer. */
public final class TestSliced1 {

    private TestSliced1() {
    }

    /** The average of the values, rounded down. */
    public static long average(long[] values) {
        long sum = 0;
        for (int i = 0; i <= values.length; i++) {
            sum += values[i];
        }
        return sum / values.length;
    }
}
