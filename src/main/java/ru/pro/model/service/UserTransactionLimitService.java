package ru.pro.model.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.pro.model.dto.UserPaymentLimitResponse;
import ru.pro.model.dto.UserPaymentRequest;
import ru.pro.model.dto.UserPaymentResponse;
import ru.pro.model.entity.UserLimitEntity;
import ru.pro.repository.UserLimitRepository;

import java.math.BigDecimal;
import java.util.Optional;

@Service
public class UserTransactionLimitService {

    private final UserLimitRepository userLimitRepository;

    @Value("${default-user-limit}")
    private BigDecimal defaultDailyLimit;

    public UserTransactionLimitService(UserLimitRepository userLimitRepository) {
        this.userLimitRepository = userLimitRepository;
    }

    public UserPaymentLimitResponse getUserLimit(Long userId) {
        UserLimitEntity userLimit = getUserLimitEntity(userId);

        return new UserPaymentLimitResponse(
                userLimit.getUserId(),
                userLimit.getDailyLimit(),
                userLimit.getCurrentDailyLimit()
        );
    }

    @Transactional
    public UserPaymentResponse processPayment(UserPaymentRequest paymentRequest) {
        Long userId = paymentRequest.getUserId();
        BigDecimal amount = paymentRequest.getAmount();
        UserLimitEntity userLimit = getUserLimitEntity(userId);

        if (userLimit.getCurrentDailyLimit().compareTo(amount) < 0) {
            return new UserPaymentResponse(
                    false,
                    "Invalid daily limit!",
                    userLimit.getCurrentDailyLimit(),
                    paymentRequest.getTransactionId()
            );
        }

        int updateResult = userLimitRepository.decreaseLimit(userId, amount);

        if (updateResult == 0) {
            return new UserPaymentResponse(
                    false,
                    "Payment is fail",
                    paymentRequest.getAmount(),
                    paymentRequest.getTransactionId()
            );
        }

        UserLimitEntity updatedUserPaymentLimit = userLimitRepository.findByUserId(userId).orElseThrow();

        return new UserPaymentResponse(
                true,
                "Payment is successfully",
                updatedUserPaymentLimit.getCurrentDailyLimit(),
                paymentRequest.getTransactionId()
        );
    }

    private UserLimitEntity getUserLimitEntity(Long userId) {
        Optional<UserLimitEntity> userLimitOpt = userLimitRepository.findByUserId(userId);
        return userLimitOpt.orElseGet(() -> createNewUserLimit(userId));
    }

    private UserLimitEntity createNewUserLimit(Long userId) {
        UserLimitEntity newUserLimit = new UserLimitEntity(userId, defaultDailyLimit);
        return userLimitRepository.save(newUserLimit);
    }
}
