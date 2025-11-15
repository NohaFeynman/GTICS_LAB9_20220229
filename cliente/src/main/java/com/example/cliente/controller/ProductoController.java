package com.example.cliente.controller;

import com.example.cliente.model.Product;
import com.example.cliente.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ProductoController {

    @Autowired
    private ProductoService productoService;

    @GetMapping("/")
    public String inicio() {
        return "redirect:/productos";
    }

    @GetMapping("/productos")
    public String productos(
            @RequestParam(name = "id", required = false) Integer id,
            @RequestParam(name = "limpiar", required = false) String limpiar,
            Model model) {

        if (limpiar != null) {
            model.addAttribute("producto", null);
        }

        if (id != null && limpiar == null) {
            try {
                Product p = productoService.buscarPorId(id);

                if (p == null) {
                    model.addAttribute("error", "No existe un producto con ID: " + id);
                } else {
                    model.addAttribute("producto", p);
                }

            } catch (Exception e) {
                model.addAttribute("error", "Error consultando el producto con ID " + id);
            }
        }

        model.addAttribute("lista", productoService.listar());
        return "productos";
    }
}
