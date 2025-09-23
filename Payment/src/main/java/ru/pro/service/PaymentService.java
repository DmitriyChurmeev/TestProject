package ru.pro.service;

import org.springframework.stereotype.Service;
import ru.pro.dto.payment.PaymentRequest;
import ru.pro.rest.dto.ProductDto;
import ru.pro.rest.dto.UserDto;
import ru.pro.rest.exception.BalanceException;

/**
 * @author Churmeev Dmitriy
 */
@Service
public class PaymentService {

    private final ProductUserExternalService productUserExternalService;

    public PaymentService(ProductUserExternalService productUserExternalService) {
        this.productUserExternalService = productUserExternalService;
    }

    /**
     * Метод для транзакции покупки продукта для клиента
     */
    public void payProcess(PaymentRequest paymentRequestDto) {

        UserDto user = productUserExternalService.getUser(paymentRequestDto.getUserId());

        ProductDto productDto = productUserExternalService.getProductUser(paymentRequestDto.getUserId());
        if (productDto.getBalance().compareTo(paymentRequestDto.getBalance()) < 0) {
            throw new BalanceException("Quantity less than or equal to account balance");
        }

        productUserExternalService.updateBalance(user.getId(), paymentRequestDto.getBalance());
    }
}
