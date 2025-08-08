package com.GroceryBackend.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.GroceryBackend.model.Product;
import com.GroceryBackend.repository.ProductRepository;

import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "http://localhost:4200")
public class ProductController {
	 @Autowired
	    private ProductRepository productRepository;
	 
	 @GetMapping
	    public List<Product> getAllProducts() {
	        return productRepository.findAll();
	    }

	    // POST: Add product
	    @PostMapping
	    public Product addProduct(@RequestBody Product product) {
	        return productRepository.save(product);
	    }

	    // PUT: Update product
	    @PutMapping("/{id}")
	    public Product updateProduct(@PathVariable Long id, @RequestBody Product updatedProduct) {
	        Product existing = productRepository.findById(id).orElseThrow();
	        existing.setName(updatedProduct.getName());
	        existing.setDescription(updatedProduct.getDescription());
	        existing.setPrice(updatedProduct.getPrice());
	        return productRepository.save(existing);
	    }

	    // DELETE: Delete product
	    @DeleteMapping("/{id}")
	    public void deleteProduct(@PathVariable Long id) {
	        productRepository.deleteById(id);
	    }
}
