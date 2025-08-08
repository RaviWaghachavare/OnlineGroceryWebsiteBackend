package com.GroceryBackend.controller;


import com.GroceryBackend.model.Product;
import com.GroceryBackend.model.User;
import com.GroceryBackend.repository.ProductRepository;
import com.GroceryBackend.repository.UserRepository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
@CrossOrigin(origins = "http://localhost:4200")
public class UserController {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private ProductRepository productRepository;

    // Register a new user
    @PostMapping("/register")
    public String registerUser(@RequestBody User user) {
        if (userRepository.findByEmail(user.getEmail()) != null) {
            return "Email already registered.";
        }
        userRepository.save(user);
        return "User registered successfully.";
    }

    // Login user
    @PostMapping("/login")
    public String loginUser(@RequestBody User loginRequest) {
        User user = userRepository.findByEmail(loginRequest.getEmail());
        if (user != null && user.getPassword().equals(loginRequest.getPassword())) {
            return "Login successful!";
        }
        return "Invalid email or password.";
    }

    // (Optional) Get all users
    @GetMapping
    public java.util.List<User> getAllUsers() {
        return userRepository.findAll();
    }
    
    @GetMapping("/api/products")
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

}
