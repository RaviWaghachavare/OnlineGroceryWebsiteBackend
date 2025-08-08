package com.GroceryBackend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.GroceryBackend.model.Product;
public interface ProductRepository extends JpaRepository<Product, Long>{

}
