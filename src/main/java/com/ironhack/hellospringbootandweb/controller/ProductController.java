package com.ironhack.hellospringbootandweb.controller;

import com.ironhack.hellospringbootandweb.model.Product;
import com.ironhack.hellospringbootandweb.service.ProductService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;

@RestController
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // http://localhost:8080/products
    @GetMapping("/products")
    public ArrayList<Product> getProducts() {
        return productService.getProducts();
    }

    // http://localhost:8080/products/1
    @GetMapping("/products/1")
    public Product getFirstProduct() {
        return productService.getFirstProduct();
    }
}
