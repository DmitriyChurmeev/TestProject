package ru.pro.rest;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.pro.model.dto.UserPaymentLimitResponse;
import ru.pro.model.dto.UserPaymentRequest;
import ru.pro.model.dto.UserPaymentResponse;
import ru.pro.model.service.UserTransactionLimitService;

@RestController
@RequestMapping("/payment")
public class UserPaymentController {

    private final UserTransactionLimitService userTransactionLimitService;

    public UserPaymentController(UserTransactionLimitService userTransactionLimitService) {
        this.userTransactionLimitService = userTransactionLimitService;
    }

    /**
     * Получение информации о лимите клента
     */
    @GetMapping("/{userId}")
    public ResponseEntity<UserPaymentLimitResponse> getUserLimit(@PathVariable Long userId) {
        UserPaymentLimitResponse response = userTransactionLimitService.getUserLimit(userId);
        return ResponseEntity.ok(response);
    }

    /**
     * Процессинг платежа
     */
    @PostMapping("/pay")
    public ResponseEntity<UserPaymentResponse> processPayment(@Valid @RequestBody UserPaymentRequest paymentRequest) {
        UserPaymentResponse response = userTransactionLimitService.processPayment(paymentRequest);
        return ResponseEntity.ok(response);
    }
}
