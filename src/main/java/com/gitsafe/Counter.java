package com.gitsafe;

/** TEST: a counter, for the git ownership live test. */
public final class Counter {

    private int count;

    /** Adds one and returns the new count. */
    public int next() {
        return count++;
    }
}
