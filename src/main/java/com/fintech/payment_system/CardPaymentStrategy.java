package com.fintech.payment_system;

import org.springframework.stereotype.Service;

@Service
public class CardPaymentStrategy implements PaymentStrategy {

    private final MockPaymentGateway gateway;

    public CardPaymentStrategy(MockPaymentGateway gateway) {
        this.gateway = gateway;
    }

    @Override
    public String process(PaymentRequest request) {
        System.out.println(" [LOGIC] Formatting VISA/Mastercard protocol...");

        // Integration with the mock gateway
        String responseId = gateway.sendSecureRequest("https://api.card-processor.com/v1/charge",
                "{card_encrypted: *****, amount: " + request.getAmount() + "}");

        return "SUCCESS: Card charged. Ref: " + responseId;
    }

    @Override
    public String getType() {
        return "CARD";
    }
}