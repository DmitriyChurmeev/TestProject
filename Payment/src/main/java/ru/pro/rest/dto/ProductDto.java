package ru.pro.rest.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

/**
 * @author Churmeev Dmitriy
 */
public class ProductDto {

    @JsonCreator
    public ProductDto(@JsonProperty("id") Long id,
                      @JsonProperty("number") String number,
                      @JsonProperty("balance") BigDecimal balance,
                      @JsonProperty("type") String type) {
        this.id = id;
        this.number = number;
        this.balance = balance;
        this.type = type;
    }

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
