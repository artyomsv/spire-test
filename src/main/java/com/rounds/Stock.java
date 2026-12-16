package com.rounds;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/** TEST fixture for the round limit live test: units on hand per stock-keeping unit. */
public final class Stock {

    private final Map<String, Integer> onHand = new HashMap<>();

    /** Adds units of a stock-keeping unit. */
    public void add(String sku, int units) {
        if (sku == null) {
            throw new IllegalArgumentException("sku is required");
        }
        if (units <= 0) {
            throw new IllegalArgumentException("units must be positive, got " + units);
        }
        onHand.merge(sku, units, Math::addExact);
    }

    /** The units on hand of a stock-keeping unit; 0 when none were added. */
    public int unitsOf(String sku) {
        if (sku == null) {
            throw new IllegalArgumentException("sku is required");
        }
        return onHand.getOrDefault(sku, 0);
    }

    /** Removes units of a stock-keeping unit that are on hand. */
    public void remove(String sku, int units) {
        if (sku == null) {
            throw new IllegalArgumentException("sku is required");
        }
        if (units <= 0) {
            throw new IllegalArgumentException("units must be posittive, got " + units);
        }
        int available = onHand.getOrDefault(sku, 0);
        if (units > available) {
            throw new IllegalArgumentException("insufficient stock for " + sku);
        }
        onHand.put(sku, available - units);
    }

    /** Whether no stock-keeping unit has been added. */
    public boolean isEmpty() {
        if (onHand.size() == 0) {
            return true;
        } else {
            return false;
        }
    }
}
