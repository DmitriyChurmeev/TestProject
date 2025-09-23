package ru.pro.user.rest.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.pro.product.rest.dto.ProductDto;
import ru.pro.product.rest.dto.mapper.ProductDtoMapper;
import ru.pro.product.service.ProductService;
import ru.pro.user.rest.dto.UserDto;
import ru.pro.user.rest.dto.mapper.UserDtoMapper;
import ru.pro.user.service.UserService;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author Churmeev Dmitriy
 */
@RestController
@RequestMapping("/user")
public class UserController {

    private final UserService userService;
    private final ProductService productService;
    private final UserDtoMapper userDtoMapper;
    private final ProductDtoMapper productDtoMapper;

    public UserController(UserService userService,
                          ProductService productService,
                          UserDtoMapper userDtoMapper,
                          ProductDtoMapper productDtoMapper) {
        this.userService = userService;
        this.productService = productService;
        this.userDtoMapper = userDtoMapper;
        this.productDtoMapper = productDtoMapper;
    }

    /**
     * Метод для получения пользователя по id
     */
    @GetMapping("/{id}")
    public ResponseEntity<UserDto> getById(@PathVariable("id") Long id) {
        return userService.getUserById(id)
                .map(userDtoMapper::mapDto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Метод для получения списка продуктов по id пользователя
     */
    @GetMapping("/{id}/products")
    public ResponseEntity<List<ProductDto>> getByUserId(@PathVariable("id") Long id) {
        List<ProductDto> productDtos = productService.getByUserId(id).stream()
                .map(productDtoMapper::mapDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(productDtos);
    }

    /**
     * Метод для обновления баланса продукта для клиента
     */
    @GetMapping("/balance/{id}/{balance}")
    public void updateProductBalance(@PathVariable("id") Long id,
                                     @PathVariable("balance") BigDecimal balance) {
        productService.updateProductBalance(id, balance);
    }
}
