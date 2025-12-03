package com.fintech.payment_system;

public interface PaymentStrategy {
    String process(PaymentRequest request);
    String getType();
}