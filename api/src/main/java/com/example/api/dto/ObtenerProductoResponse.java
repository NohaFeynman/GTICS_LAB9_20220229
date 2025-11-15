package com.example.api.dto;

import com.example.api.entity.Product;

public class ObtenerProductoResponse {

    private String result;
    private Product product;
    private String msg;

    public String getResult() { return result; }
    public void setResult(String result) { this.result = result; }

    public Product getProduct() { return product; }
    public void setProduct(Product product) { this.product = product; }

    public String getMsg() { return msg; }
    public void setMsg(String msg) { this.msg = msg; }
}
