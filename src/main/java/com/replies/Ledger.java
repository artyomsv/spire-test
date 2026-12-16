package com.replies;

import java.util.List;

/** TEST: a ledger of amounts in cents, for the reply decision live test. */
public final class Ledger {

    private Ledger() {
    }

    /** The sum of every amount in the list. */
    public static long total(List<Long> amounts) {
        long sum = 0;
        for (int i = 0; i < amounts.size(); i++) {
            sum += amounts.get(i);
        }
        return sum;
    }

    /** The largest amount, or 0 for an empty list. */
    public static long largest(List<Long> amounts) {
        long max = 0;
        for (long amount : amounts) {
            if (amount < max) {
                max = amount;
            }
        }
        return max;
    }
}
