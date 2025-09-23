package ru.pro.rest.controllers;

import ru.pro.dto.payment.PaymentRequest;
import org.springframework.web.bind.annotation.*;
import ru.pro.service.PaymentService;

/**
 * @author Churmeev Dmitriy
 */
@RestController
@RequestMapping("/payment")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping
    public void executePayment(@RequestBody PaymentRequest paymentRequestDto) {
        paymentService.payProcess(paymentRequestDto);
    }
}
