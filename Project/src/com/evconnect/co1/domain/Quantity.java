package com.evconnect.co1.domain;

import java.util.Objects;

/**
 * CO-1: Value object representing a strictly positive whole quantity
 * (e.g., booking duration in hours or kWh blocks).
 */
public final class Quantity {
    private final int value;

    private Quantity(int value) {
        if (value < 1) {
            throw new IllegalArgumentException("Quantity must be >= 1, got: " + value);
        }
        this.value = value;
    }

    public static Quantity of(int value) {
        return new Quantity(value);
    }

    public int value() {
        return value;
    }

    public Quantity plus(Quantity other) {
        return new Quantity(Math.addExact(this.value, other.value));
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Quantity quantity)) return false;
        return value == quantity.value;
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }

    @Override
    public String toString() {
        return String.valueOf(value);
    }
}
