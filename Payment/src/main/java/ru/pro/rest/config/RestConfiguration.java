package ru.pro.rest.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;
import ru.pro.rest.handler.ProductErrorHandler;

import java.time.Duration;

/**
 * @author Churmeev Dmitriy
 */
@Configuration
public class RestConfiguration {

    @Value("${external.service.product.url}")
    private String productsUrl;
    @Value("${external.service.product.connect-timeout}")
    private Duration productsReadTimeout;
    @Value("${external.service.product.read-timeout}")
    private Duration productsConnectionTimeout;

    private final ProductErrorHandler productErrorHandler;

    public RestConfiguration(ProductErrorHandler productErrorHandler) {
        this.productErrorHandler = productErrorHandler;
    }

    @Bean
    public RestTemplate productRestTemplate() {
        return new RestTemplateBuilder()
                .rootUri(productsUrl)
                .readTimeout(productsReadTimeout)
                .connectTimeout(productsConnectionTimeout)
                .errorHandler(productErrorHandler)
                .build();
    }
}
