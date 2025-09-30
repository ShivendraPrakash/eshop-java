package com.nagarro.eshop_java.controller;

import com.nagarro.eshop_java.model.Product;
import com.nagarro.eshop_java.service.ProductService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final ProductService svc;
    public ProductController(ProductService svc){ this.svc = svc; }

    @GetMapping
    public List<Product> list(){ return svc.all(); }

    @GetMapping("/{id}")
    public Product get(@PathVariable Long id){ return svc.get(id); }
}
