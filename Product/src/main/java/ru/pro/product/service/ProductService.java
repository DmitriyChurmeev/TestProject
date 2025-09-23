package ru.pro.product.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.pro.product.entity.ProductEntity;
import ru.pro.product.model.Product;
import ru.pro.product.model.mapper.ProductMapper;
import ru.pro.product.repository.ProductRepository;
import ru.pro.user.entity.UserEntity;
import ru.pro.user.repository.UserRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;
    private final UserRepository userRepository;

    @Autowired
    public ProductService(ProductRepository productRepository,
                          ProductMapper productMapper,
                          UserRepository userRepository) {
        this.productRepository = productRepository;
        this.productMapper = productMapper;
        this.userRepository = userRepository;
    }

    public Product createProduct(String number, BigDecimal balance, String type, Long userId) {
        UserEntity user = userRepository.getUserById(userId).orElseThrow();
        ProductEntity newProduct = productRepository.save(new ProductEntity(null, number, balance, type, user));
        return productMapper.mapEntity(newProduct);
    }

    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id)
                .map(productMapper::mapEntity);
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll().stream()
                .map(productMapper::mapEntity)
                .collect(Collectors.toList());
    }

    public List<Product> getByUserId(Long id) {
        return productRepository.findByUserId(id)
                .stream()
                .map(productMapper::mapEntity)
                .collect(Collectors.toList());
    }

    public void updateProductBalance(Long id, BigDecimal balance) {
        productRepository.updateProductBalance(id, balance);
    }
}

