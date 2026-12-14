package com.waits;

/** TEST: a small class for the required checks live test. */
public final class RetryDelay {

    private static final long MAX_MILLIS = 60_000;

    private RetryDelay() {
    }

    /** The delay before the given attempt, doubled each time and never longer than one minute. */
    public static long millis(int attempt) {
        if (attempt < 1) throw new IllegalArgumentException("attempt must be 1 or more, got " + attempt);
        return Math.min(MAX_MILLIS, 1000L << Math.min(attempt - 1, 6));
    }
}
