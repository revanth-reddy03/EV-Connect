package com.evconnect.co3.patterns;

import com.evconnect.co1.domain.Money;
import com.evconnect.co1.domain.Percentage;
import com.evconnect.co1.domain.Quantity;

/**
 * CO-3: Strategy pattern for charging tariff calculations.
 */
@FunctionalInterface
public interface DynamicPricingStrategy {
    Money calculateTotal(Money baseRatePerHour, Quantity hours);

    static DynamicPricingStrategy standard() {
        return (rate, hours) -> rate.times(hours);
    }

    static DynamicPricingStrategy offPeakDiscount(Percentage discount) {
        return (rate, hours) -> rate.times(hours).minus(discount);
    }
}
