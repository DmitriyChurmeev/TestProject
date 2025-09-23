package ru.pro.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import ru.pro.model.entity.UserLimitEntity;

import java.math.BigDecimal;
import java.util.Optional;

@Repository
public interface UserLimitRepository extends JpaRepository<UserLimitEntity, Long> {

    Optional<UserLimitEntity> findByUserId(Long userId);

    /**
     * Сброс лимита для всех пользователей
     */
    @Modifying
    @Query("UPDATE UserLimitEntity ul SET ul.currentDailyLimit = :newDailyLimit WHERE AND ul.currentDailyLimit < :newDailyLimit")
    int resetDailyLimits(@Param("newDailyLimit") BigDecimal newDailyLimit);

    /**
     * Изменение лимита для пользователя
     */
    @Modifying
    @Query("UPDATE UserLimitEntity ul SET ul.currentDailyLimit = ul.currentDailyLimit - :amount WHERE ul.userId = :userId AND ul.currentDailyLimit >= :amount")
    int decreaseLimit(@Param("userId") Long userId, @Param("amount") BigDecimal amount);

}
