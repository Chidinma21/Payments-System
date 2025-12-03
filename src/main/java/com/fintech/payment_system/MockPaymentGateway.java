package com.fintech.payment_system;

import org.springframework.stereotype.Component;
import java.util.UUID;

@Component
public class MockPaymentGateway {

    public String sendSecureRequest(String endpoint, String payload) {
        System.out.println("   [GATEWAY] Opening secure TLS 1.3 connection to " + endpoint + "...");

        try {
            // Simulate network latency
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("   [GATEWAY] Payload sent. Waiting for ACK...");
        return "TXN_" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
}