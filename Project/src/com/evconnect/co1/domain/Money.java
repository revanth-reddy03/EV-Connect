package com.evconnect.co1.domain;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

/**
 * CO-1: Immutable value object for monetary amounts in EVConnect.
 * Stores values as integer minor units (e.g. paise/cents) to eliminate binary floating-point drift.
 */
public final class Money {
    private final long minor;
    private final Currency currency;

    private Money(long minor, Currency currency) {
        if (minor < 0) {
            throw new IllegalArgumentException("Money amount cannot be negative: " + minor);
        }
        this.minor = minor;
        this.currency = Objects.requireNonNull(currency, "Currency cannot be null");
    }

    public static Money ofMinor(long minor, Currency currency) {
        return new Money(minor, currency);
    }

    public static Money of(String decimalAmount, Currency currency) {
        Objects.requireNonNull(decimalAmount, "Amount string cannot be null");
        Objects.requireNonNull(currency, "Currency cannot be null");
        BigDecimal bd = new BigDecimal(decimalAmount).setScale(currency.getMinorUnits(), RoundingMode.HALF_EVEN);
        if (bd.signum() < 0) {
            throw new IllegalArgumentException("Price cannot be negative: " + decimalAmount);
        }
        long minorUnits = bd.movePointRight(currency.getMinorUnits()).longValueExact();
        return new Money(minorUnits, currency);
    }

    public long getMinor() {
        return minor;
    }

    public Currency getCurrency() {
        return currency;
    }

    public Money plus(Money other) {
        requireSameCurrency(other);
        return new Money(Math.addExact(this.minor, other.minor), this.currency);
    }

    public Money minus(Money other) {
        requireSameCurrency(other);
        if (this.minor < other.minor) {
            throw new IllegalArgumentException("Resulting money cannot be negative");
        }
        return new Money(this.minor - other.minor, this.currency);
    }

    public Money minus(Percentage discount) {
        Money discountAmount = discount.applyTo(this);
        long remaining = Math.max(0, this.minor - discountAmount.minor);
        return new Money(remaining, this.currency);
    }

    public Money times(Quantity quantity) {
        return new Money(Math.multiplyExact(this.minor, quantity.value()), this.currency);
    }

    private void requireSameCurrency(Money other) {
        Objects.requireNonNull(other, "Other money cannot be null");
        if (this.currency != other.currency) {
            throw new CurrencyMismatchException(
                "Cannot operate on different currencies: " + this.currency + " vs " + other.currency
            );
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Money money)) return false;
        return minor == money.minor && currency == money.currency;
    }

    @Override
    public int hashCode() {
        return Objects.hash(minor, currency);
    }

    @Override
    public String toString() {
        BigDecimal value = BigDecimal.valueOf(minor).movePointLeft(currency.getMinorUnits());
        return currency + " " + value.toPlainString();
    }
}
