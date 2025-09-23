package ru.pro.product.rest.dto.mapper;

import org.springframework.stereotype.Service;
import ru.pro.product.model.Product;
import ru.pro.product.rest.dto.ProductDto;

@Service
public class ProductDtoMapper {

    public ProductDto mapDto(Product model) {
        return new ProductDto(model.getId(), model.getNumber(), model.getBalance(), model.getType());
    }
}
