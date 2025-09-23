package ru.pro.rest;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.pro.model.dto.UserPaymentLimitResponse;
import ru.pro.model.dto.UserPaymentRequest;
import ru.pro.model.dto.UserPaymentResponse;
import ru.pro.model.service.PaymentLimitService;

@RestController
@RequestMapping("/payment")
public class UserPaymentController {

    @Autowired
    private PaymentLimitService paymentLimitService;

    /**
     * Получение информации о лимите клента
     */
    @GetMapping("/{userId}")
    public ResponseEntity<UserPaymentLimitResponse> getUserLimit(@PathVariable Long userId) {
        UserPaymentLimitResponse response = paymentLimitService.getUserLimit(userId);
        return ResponseEntity.ok(response);
    }

    /**
     * Процессинг платежа
     */
    @PostMapping("/pay")
    public ResponseEntity<UserPaymentResponse> processPayment(@Valid @RequestBody UserPaymentRequest paymentRequest) {
        UserPaymentResponse response = paymentLimitService.processPayment(paymentRequest);
        return ResponseEntity.ok(response);
    }

    /**
     * Сброс лимита для клиента
     */
    @PostMapping("/restore")
    public ResponseEntity<UserPaymentResponse> restoreLimit(@Valid @RequestBody UserPaymentRequest paymentRequest) {
        UserPaymentResponse response = paymentLimitService.restoreLimit(paymentRequest);
        return ResponseEntity.ok(response);
    }
}
