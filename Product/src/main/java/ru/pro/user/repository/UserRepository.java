package ru.pro.user.repository;

import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import ru.pro.user.entity.UserEntity;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, Long> {

    @Transactional
    @Modifying
    @Query(value = "UPDATE users SET username = ?2 WHERE id = ?1", nativeQuery = true)
    void updateUser(Long id, String userName);

    Optional<UserEntity> getUserById(Long id);
}
