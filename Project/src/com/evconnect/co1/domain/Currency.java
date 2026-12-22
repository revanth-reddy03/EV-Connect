package com.evconnect.co1.domain;

/**
 * CO-1: Closed set of supported currencies with their exact minor unit scale.
 */
public enum Currency {
    INR(2),
    USD(2),
    EUR(2),
    JPY(0);

    private final int minorUnits;

    Currency(int minorUnits) {
        this.minorUnits = minorUnits;
    }

    public int getMinorUnits() {
        return minorUnits;
    }
}
