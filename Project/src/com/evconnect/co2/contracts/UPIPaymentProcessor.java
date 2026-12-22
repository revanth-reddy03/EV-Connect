package com.evconnect.co2.contracts;

import com.evconnect.co1.domain.Money;

public class UPIPaymentProcessor implements PaymentProcessor {
    @Override
    public String processPayment(String bookingId, Money amount) {
        if (bookingId == null || bookingId.isBlank() || amount == null) {
            throw new IllegalArgumentException("Booking ID and amount are required");
        }
        return "UPI-TXN-" + bookingId + "-" + amount.getMinor();
    }

    @Override
    public String methodName() {
        return "UPI";
    }
}
