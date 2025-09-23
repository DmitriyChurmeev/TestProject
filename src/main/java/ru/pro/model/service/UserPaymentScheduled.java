package ru.pro.model.service;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import ru.pro.repository.UserLimitRepository;

import java.math.BigDecimal;

@Component
public class UserPaymentScheduled {

    private static final BigDecimal DEFAULT_DAILY_LIMIT = new BigDecimal("10000.00");
    private final UserLimitRepository userLimitRepository;

    public UserPaymentScheduled(UserLimitRepository userLimitRepository) {
        this.userLimitRepository = userLimitRepository;
    }

    @Transactional
    @Scheduled(cron = "0 0 0 * * ?")
    public void resetAllDailyLimits() {
        userLimitRepository.resetDailyLimits(DEFAULT_DAILY_LIMIT);
    }
}
