package ru.pro.dto.product;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

/**
 * @author Churmeev Dmitriy
 */
public class ProductUserResponse {

    @JsonProperty("id")
    private Long id;
    @JsonProperty("number")
    private String number;
    @JsonProperty("balance")
    private BigDecimal balance;
    @JsonProperty("type")
    private String type;

    public Long getId() {
        return id;
    }

    public String getNumber() {
        return number;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public String getType() {
        return type;
    }
}
