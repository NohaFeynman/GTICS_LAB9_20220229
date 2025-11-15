package com.example.cliente.service;

import com.example.cliente.dto.ProductoDto;
import com.example.cliente.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

@Service
public class ProductoService {

    private final String BASE_URL = "http://localhost:8080/api/product";

    @Autowired
    RestTemplate restTemplate;

    private HttpEntity<String> createHeaders() {
        HttpHeaders headers = new HttpHeaders();
        headers.setBasicAuth("noha", "123456"); // cambia según tu API
        return new HttpEntity<>(headers);
    }

    public List<Product> listar() {
        ResponseEntity<Product[]> response = restTemplate.exchange(
                BASE_URL,
                HttpMethod.GET,
                createHeaders(),
                Product[].class
        );

        return Arrays.asList(response.getBody());
    }


    public Product buscarPorId(Integer id) {
        try {
            ResponseEntity<ProductoDto> response = restTemplate.exchange(
                    BASE_URL + "/" + id,
                    HttpMethod.GET,
                    createHeaders(),
                    ProductoDto.class
            );

            ProductoDto dto = response.getBody();
            return (dto != null && "success".equals(dto.getResult())) ? dto.getProduct() : null;
        } catch (Exception e) {
            return null;
        }
    }


}
