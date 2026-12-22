package com.evconnect.co2.contracts;

import com.evconnect.co1.domain.Money;

/**
 * CO-2: Role-based interface for EV charging payments.
 */
public interface PaymentProcessor {
    String processPayment(String bookingId, Money amount);
    String methodName();
}
