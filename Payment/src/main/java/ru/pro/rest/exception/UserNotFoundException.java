package ru.pro.rest.exception;

/**
 * @author Churmeev Dmitriy
 */
public class UserNotFoundException extends RuntimeException {

    public UserNotFoundException(String s) {
        super(s);
    }
}
