package com.fintech.payment_system;

import org.springframework.stereotype.Service;

@Service
public class BankTransferStrategy implements PaymentStrategy {

    private final MockPaymentGateway gateway;

    public BankTransferStrategy(MockPaymentGateway gateway) {
        this.gateway = gateway;
    }

    @Override
    public String process(PaymentRequest request) {
        System.out.println(" [LOGIC] Initiating NIBSS Instant Payment (NIP) flow...");
        System.out.println(" [LOGIC] Validating Sender Account: " + request.getSourceAccountNumber());

        // Integration with Mock Gateway
        String responseId = gateway.sendSecureRequest("https://api.nibss.ng/nip/transfer",
                "{source: " + request.getSourceAccountNumber() + ", dest: " + request.getDestAccountNumber() + "}");

        return "SUCCESS: Bank Transfer Completed. Ref: " + responseId;
    }

    @Override
    public String getType() {
        return "BANK_TRANSFER";
    }
}