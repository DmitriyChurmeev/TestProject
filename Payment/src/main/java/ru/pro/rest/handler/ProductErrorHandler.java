package ru.pro.rest.handler;

import org.springframework.http.HttpMethod;
import org.springframework.http.client.ClientHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.client.ResponseErrorHandler;
import ru.pro.rest.exception.ProductException;

import java.io.IOException;
import java.net.URI;

/**
 * @author Churmeev Dmitriy
 */
@Component
public class ProductErrorHandler implements ResponseErrorHandler {

    @Override
    public boolean hasError(ClientHttpResponse response) throws IOException {
        return response.getStatusCode().is5xxServerError()
                || response.getStatusCode().is4xxClientError();
    }

    @Override
    public void handleError(URI url, HttpMethod method, ClientHttpResponse response) throws IOException {
        throw new ProductException("Error during payment process!");
    }
}