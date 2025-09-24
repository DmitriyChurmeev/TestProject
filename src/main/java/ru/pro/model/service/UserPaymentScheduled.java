package ru.pro.model.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import ru.pro.repository.UserLimitRepository;

import java.math.BigDecimal;

@Component
public class UserPaymentScheduled {

    @Value("${default-user-limit}")
    private BigDecimal defaultDailyLimit;

    private final UserLimitRepository userLimitRepository;

    public UserPaymentScheduled(UserLimitRepository userLimitRepository) {
        this.userLimitRepository = userLimitRepository;
    }

    @Transactional
    @Scheduled(cron = "0 0 0 * * ?")
    public void resetAllDailyLimits() {
        userLimitRepository.resetDailyLimits(defaultDailyLimit);
    }
}
