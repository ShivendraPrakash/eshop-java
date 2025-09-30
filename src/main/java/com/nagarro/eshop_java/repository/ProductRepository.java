package com.nagarro.eshop_java.repository;

import com.nagarro.eshop_java.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ProductRepository extends JpaRepository<Product, Long> {}
