package com.nagarro.eshop_java.service;

import com.nagarro.eshop_java.model.Product;
import com.nagarro.eshop_java.repository.ProductRepository;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class ProductService {
    private final ProductRepository repo;
    public ProductService(ProductRepository repo){this.repo = repo;}
    public List<Product> all(){ return repo.findAll(); }
    public Product get(Long id){ return repo.findById(id).orElse(null); }
}
