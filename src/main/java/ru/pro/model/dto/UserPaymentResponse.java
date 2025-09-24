package ru.pro.model.dto;

import java.math.BigDecimal;

public record UserPaymentResponse(boolean success, String message,
                               BigDecimal remainingLimit,
                               String transactionId) {}
