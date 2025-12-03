package com.fintech.payment_system;

import org.apache.coyote.BadRequestException;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class PaymentService {

    private final Map<String, PaymentStrategy> strategyMap;

    @Value("${app.security.api-key}")
    private String validApiKey;

    public PaymentService(List<PaymentStrategy> strategies) {
        this.strategyMap = strategies.stream()
                .collect(Collectors.toMap(PaymentStrategy::getType, strategy -> strategy));
    }

    public String processSecurePayment(PaymentRequest request, String apiKey) {

        if (!validApiKey.equals(apiKey)) {
            System.out.println(" [SECURITY_ALERT] Invalid API Key attempt!");
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Unauthorized: Invalid API Key");
        }

        if (request.getAmount().signum() <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid Amount: Must be positive");
        }

        String maskedAccount = "N/A";
        if (request.getSourceAccountNumber() != null) {
            maskedAccount = "****" + request.getSourceAccountNumber().substring(Math.max(0, request.getSourceAccountNumber().length() - 4));
        }
        System.out.println("INFO: Processing secure request for User. Account: " + maskedAccount);

        PaymentStrategy strategy = strategyMap.get(request.getPaymentMethod());
        if (strategy == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Unsupported Payment Method");
        }

        return strategy.process(request);
    }
}