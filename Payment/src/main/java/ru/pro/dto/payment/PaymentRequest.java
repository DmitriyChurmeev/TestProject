package ru.pro.dto.payment;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

/**
 * @author Churmeev Dmitriy
 */
public class PaymentRequest {

    @JsonProperty("userId")
    private Long userId;

    @JsonProperty("balance")
    private BigDecimal balance;

    @JsonCreator
    public PaymentRequest(@JsonProperty("userId") Long userId,
                          @JsonProperty("balance") BigDecimal balance) {
        this.userId = userId;
        this.balance = balance;
    }

    public Long getUserId() {
        return userId;
    }


    public BigDecimal getBalance() {
        return balance;
    }

}
