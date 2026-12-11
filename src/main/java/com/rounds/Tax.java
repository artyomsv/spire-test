package com.rounds;

/** TEST fixture for the round-aware re-review live test (round 2). */
public final class Tax {

    private Tax() {
    }

    public static double vat(double netAmount, int ratePercent) {
        return netAmount * ratePercent / 100;
    }
}
