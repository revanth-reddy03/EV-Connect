package com.evconnect.co1.domain;

import java.util.Objects;

/**
 * CO-1: Value object representing a discount or tax percentage (0.00% to 100.00%)
 * stored in basis points (0..10000) to avoid floating-point errors.
 */
public final class Percentage {
    private final int basisPoints;

    private Percentage(int basisPoints) {
        if (basisPoints < 0 || basisPoints > 10_000) {
            throw new IllegalArgumentException("Percentage must be between 0 and 100% (0..10000 bp), got: " + basisPoints);
        }
        this.basisPoints = basisPoints;
    }

    public static Percentage ofBasisPoints(int basisPoints) {
        return new Percentage(basisPoints);
    }

    public static Percentage ofPercent(int wholePercent) {
        return new Percentage(wholePercent * 100);
    }

    public int getBasisPoints() {
        return basisPoints;
    }

    public Money applyTo(Money amount) {
        long discountMinor = (amount.getMinor() * basisPoints + 5_000) / 10_000;
        return Money.ofMinor(discountMinor, amount.getCurrency());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Percentage that)) return false;
        return basisPoints == that.basisPoints;
    }

    @Override
    public int hashCode() {
        return Objects.hash(basisPoints);
    }

    @Override
    public String toString() {
        return String.format("%.2f%%", basisPoints / 100.0);
    }
}
