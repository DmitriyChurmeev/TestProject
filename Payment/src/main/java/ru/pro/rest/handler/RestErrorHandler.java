package ru.pro.rest.handler;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import ru.pro.rest.exception.BalanceException;
import ru.pro.rest.exception.ProductException;
import ru.pro.rest.exception.UserNotFoundException;

/**
 * @author Churmeev Dmitriy
 */
@RestControllerAdvice
public class RestErrorHandler {

    @ExceptionHandler(ProductException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public PaymentErrorDto productNotFound(ProductException exception) {
        return new PaymentErrorDto(HttpStatus.NOT_FOUND.toString(),
                "ProductNotFound");
    }

    @ExceptionHandler(BalanceException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public PaymentErrorDto balanceIsIncorrect(BalanceException exception) {
        return new PaymentErrorDto(HttpStatus.CONFLICT.toString(),
                "Balance value is incorrect!");
    }

    @ExceptionHandler(UserNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public PaymentErrorDto userIsNotExist(UserNotFoundException exception) {
        return new PaymentErrorDto(HttpStatus.NOT_FOUND.toString(),
                "User not found!");
    }
    
}
