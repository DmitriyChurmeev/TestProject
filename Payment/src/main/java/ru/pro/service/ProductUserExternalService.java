package ru.pro.service;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;
import ru.pro.rest.dto.ProductDto;
import ru.pro.rest.dto.UserDto;
import ru.pro.rest.exception.ProductException;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author Churmeev Dmitriy
 */
@Service
public class ProductUserExternalService {

    String productUrl = "/product/%s";
    String userUrl = "/user/%s";
    String userProductsUrl = "/user/%s/products";
    String userProductsUpdateBalanceUrl = "/user/balance/{id}/{balance}";

    private final RestTemplate productRestTemplate;

    public ProductUserExternalService(RestTemplate productRestTemplate) {
        this.productRestTemplate = productRestTemplate;
    }

    public ProductDto getProductUser(Long productId) {
        ResponseEntity<ProductDto> product = null;
        try {
            product = productRestTemplate.getForObject(String.format(productUrl), ResponseEntity.class);
        } catch (HttpClientErrorException e) {
            if (HttpStatus.NOT_FOUND.equals(e.getStatusCode())) {
                String errMsg = String.format("Product %s not found!", productId);
                throw new ProductException(errMsg);
            }
        }
        return product.getBody();
    }

    public UserDto getUser(Long userId) {
        ResponseEntity<UserDto> user = null;
        try {
            user = productRestTemplate.getForObject(String.format(userUrl, userId), ResponseEntity.class);

        } catch (HttpClientErrorException e) {
            if (HttpStatus.NOT_FOUND.equals(e.getStatusCode())) {
                String errMsg = String.format("User %s not found!", userId);
                throw new ProductException(errMsg);
            }
        }

        return user.getBody();
    }


    public List<ProductDto> getUserProducts(Long userId) {
        ResponseEntity<List<ProductDto>> productResponse = productRestTemplate.getForObject(String.format(userProductsUrl, userId), ResponseEntity.class);
        return productResponse.getBody();

    }

    public void updateBalance(Long userId, BigDecimal balance) {
        productRestTemplate.getForObject(String.format(userProductsUpdateBalanceUrl, userId, balance), ResponseEntity.class);
    }
}
