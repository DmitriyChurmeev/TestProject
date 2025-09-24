package ru.pro.model.dto;

import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public class UserPaymentRequest {

    @NotNull
    private Long userId;

    @NotNull
    private BigDecimal amount;

    private String transactionId;

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }
}