package com.example.api.controller;

import com.example.api.entity.Product;
import com.example.api.repository.ProductRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/product")
public class ProductApiController {

    private final ProductRepository productRepository;

    public ProductApiController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @GetMapping("")
    public List<Product> listar() {
        return productRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> obtener(@PathVariable("id") String idStr) {

        Map<String, Object> resp = new HashMap<>();

        int id;
        try {
            id = Integer.parseInt(idStr);
        } catch (NumberFormatException e) {
            resp.put("result", "failure");
            resp.put("msg", "El id debe ser numérico");
            return ResponseEntity.badRequest().body(resp);
        }

        Optional<Product> opt = productRepository.findById(id);

        if (opt.isEmpty()) {
            resp.put("result","failure");
            resp.put("msg","No existe el producto con id " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(resp);
        }

        resp.put("result","success");
        resp.put("product", opt.get());
        return ResponseEntity.ok(resp);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String,Object>> borrar(@PathVariable("id") String idStr) {

        Map<String, Object> resp = new HashMap<>();

        int id;
        try {
            id = Integer.parseInt(idStr);
        } catch (Exception e) {
            resp.put("result","failure");
            resp.put("msg","El id debe ser numérico");
            return ResponseEntity.badRequest().body(resp);
        }

        if (!productRepository.existsById(id)) {
            resp.put("result","failure");
            resp.put("msg","No existe el producto con id " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(resp);
        }

        productRepository.deleteById(id);

        resp.put("result","success");
        resp.put("msg","Producto eliminado correctamente");

        return ResponseEntity.ok(resp);
    }
}
