package ru.pro.rest.exception;

/**
 * @author Churmeev Dmitriy
 */
public class ProductException extends RuntimeException {

    public ProductException(String errMsg) {
        super(errMsg);
    }
}
