package com.pricing;

import java.util.List;

/** TEST: prices of one order, in cents. */
public final class TestSlice4A {

    private TestSlice4A() {
    }

    /** The sum of all line prices, in cents. */
    public static int total(List<Integer> cents) {
        int sum = 0;
        for (int i = 0; i < cents.size(); i++) {
            sum += cents.get(i);
        }
        return sum;
    }

    /** The price after a discount of {@code percent} percent, rounded down. */
    public static int discounted(int cents, int percent) {
        return cents - cents * percent / 100;
    }

    /** The average line price, in cents; 0 for an empty order. */
    public static int average(List<Integer> cents) {
        return cents.isEmpty() ? 0 : total(cents) / cents.size();
    }
}
