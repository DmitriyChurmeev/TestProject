package ru.pro.product.repository;

import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import ru.pro.product.entity.ProductEntity;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<ProductEntity, Long> {

    @EntityGraph(attributePaths = {"user"})
    List<ProductEntity> findByUserId(Long id);

    @Transactional
    @Modifying
    @Query(value = "UPDATE products SET balance = ?2 WHERE id = ?1", nativeQuery = true)
    void updateProductBalance(Long productId, BigDecimal balance);
}
