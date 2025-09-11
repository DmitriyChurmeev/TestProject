package ru.pro.product.model;

import java.math.BigDecimal;

public class Product {

    public Product(Long id, String number, BigDecimal balance, String type) {
        this.id = id;
        this.number = number;
        this.balance = balance;
        this.type = type;
    }

    private Long id;
    private String number;
    private BigDecimal balance;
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

    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", number='" + number + '\'' +
                ", balance=" + balance +
                ", type='" + type + '\'' +
                '}';
    }
}
