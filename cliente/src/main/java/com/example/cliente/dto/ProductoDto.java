package com.example.cliente.dto;

import com.example.cliente.model.Product;

public class ProductoDto {
    private String result;
    private Product product;

    public String getResult() {
        return result;
    }

    public void setResult(String result) {
        this.result = result;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }
}
