package com.evconnect.co3.patterns;

import com.evconnect.co1.domain.Money;
import com.evconnect.co2.contracts.PaymentProcessor;

/**
 * CO-3: Decorator pattern adding audit logging around any PaymentProcessor.
 */
public class LoggingPaymentDecorator implements PaymentProcessor {
    private final PaymentProcessor delegate;

    public LoggingPaymentDecorator(PaymentProcessor delegate) {
        this.delegate = delegate;
    }

    @Override
    public String processPayment(String bookingId, Money amount) {
        System.out.println("[AUDIT] Initiating " + delegate.methodName() + " payment for " + bookingId + ": " + amount);
        String txnId = delegate.processPayment(bookingId, amount);
        System.out.println("[AUDIT] Completed payment. Reference: " + txnId);
        return txnId;
    }

    @Override
    public String methodName() {
        return delegate.methodName() + "+Logged";
    }
}
