package ru.pro.product.model.mapper;

import org.springframework.stereotype.Service;
import ru.pro.product.entity.ProductEntity;
import ru.pro.product.model.Product;

@Service
public class ProductMapper {

    public Product mapEntity(ProductEntity entity) {
        return new Product(entity.getId(), entity.getNumber(), entity.getBalance(), entity.getType());
    }
}
