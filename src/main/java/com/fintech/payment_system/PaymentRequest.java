package com.fintech.payment_system;

import java.math.BigDecimal;

public class PaymentRequest {
    private String paymentMethod; // "CARD" or "BANK_TRANSFER"
    private BigDecimal amount;
    private String currency;
    private String sourceAccountNumber; 
    private String destAccountNumber;

    // Getters and Setters
    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }

    public String getSourceAccountNumber() { return sourceAccountNumber; }
    public void setSourceAccountNumber(String sourceAccountNumber) { this.sourceAccountNumber = sourceAccountNumber; }

    public String getDestAccountNumber() { return destAccountNumber; }
    public void setDestAccountNumber(String destAccountNumber) { this.destAccountNumber = destAccountNumber; }
}