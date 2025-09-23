package ru.pro.model.dto;

import java.math.BigDecimal;

public class UserPaymentLimitResponse {
    private Long userId;
    private BigDecimal dailyLimit;
    private BigDecimal currentDailyLimit;

    public UserPaymentLimitResponse(Long userId,
                                    BigDecimal dailyLimit,
                                    BigDecimal currentDailyLimit) {
        this.userId = userId;
        this.dailyLimit = dailyLimit;
        this.currentDailyLimit = currentDailyLimit;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public BigDecimal getDailyLimit() {
        return dailyLimit;
    }

    public void setDailyLimit(BigDecimal dailyLimit) {
        this.dailyLimit = dailyLimit;
    }

    public BigDecimal getCurrentDailyLimit() {
        return currentDailyLimit;
    }

    public void setCurrentDailyLimit(BigDecimal currentDailyLimit) {
        this.currentDailyLimit = currentDailyLimit;
    }
}
