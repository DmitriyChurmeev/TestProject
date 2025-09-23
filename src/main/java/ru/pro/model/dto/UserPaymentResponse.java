package ru.pro.model.dto;

import java.math.BigDecimal;

public class UserPaymentResponse {
    private boolean success;
    private String message;
    private BigDecimal remainingLimit;
    private String transactionId;

    public UserPaymentResponse(boolean success, String message,
                               BigDecimal remainingLimit,
                               String transactionId) {
        this.success = success;
        this.message = message;
        this.remainingLimit = remainingLimit;
        this.transactionId = transactionId;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public BigDecimal getRemainingLimit() {
        return remainingLimit;
    }

    public void setRemainingLimit(BigDecimal remainingLimit) {
        this.remainingLimit = remainingLimit;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }
}
