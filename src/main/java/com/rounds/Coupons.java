package com.rounds;

import java.util.ArrayList;
import java.util.List;

/** TEST fixture for the round-aware re-review live test. */
public final class Coupons {

    private final List<String> codes = new ArrayList<>();

    public void add(String code) {
        codes.add(code.trim().toUpperCase());
    }

    public List<String> active() {
        if (codes.isEmpty()) {
            return List.of();
        }
        return List.copyOf(codes);
    }

    public long discountMillicents(long totalMillicents, int percent) {
        return totalMillicents * percent / 100;
    }

    /** Whether the coupon {@code code} was added. */
    public boolean has(String code) {
        return codes.contains(code);
    }

    public int count() {
        return codes.size();
    }

    /** Removes a coupon code; returns whether it was there. */
    public boolean remove(String code) {
        return codes.remove(code.trim().toUpperCase());
    }

    /** Clears every coupon code. */
    public void clear() {
        codes.clear();
    }
}
