package com.exemplo.produtoapi.Controllers;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.exemplo.produtoapi.Models.Product;

@RestController
@RequestMapping("/api")
public class ProductController {

    private List<Product> products = new ArrayList<>();

    @PostMapping("/produtos")
    public Product createProduct(@RequestBody Product product) {
        products.add(product);
        return product;
    }

    @GetMapping("/produtos")
    public List<Product> getProducts() {
        return products;
    }

}