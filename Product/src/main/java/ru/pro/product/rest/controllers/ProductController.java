package ru.pro.product.rest.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.pro.product.rest.dto.ProductDto;
import ru.pro.product.rest.dto.mapper.ProductDtoMapper;
import ru.pro.product.service.ProductService;

/**
 * @author Churmeev Dmitriy
 */
@RestController
@RequestMapping("/product")
public class ProductController {

    private final ProductService productService;
    private final ProductDtoMapper productDtoMapper;

    public ProductController(ProductService productService, ProductDtoMapper productDtoMapper) {
        this.productService = productService;
        this.productDtoMapper = productDtoMapper;
    }

    /**
     * Метод получения продукта по id
     */
    @GetMapping("/{id}")
    public ResponseEntity<ProductDto> getById(@PathVariable("id") Long id) {
        return productService.getProductById(id)
                .map(productDtoMapper::mapDto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
