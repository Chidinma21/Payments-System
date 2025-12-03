package com.fintech.payment_system;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/payment")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping("/process")
    public String processPayment(
            @RequestHeader(value = "X-API-KEY") String apiKey,
            @RequestBody PaymentRequest request) {
        return paymentService.processSecurePayment(request, apiKey);
    }
}