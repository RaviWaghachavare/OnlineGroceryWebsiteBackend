package com.GroceryBackend.service;

import com.GroceryBackend.model.User;
import com.GroceryBackend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository repo;

    public User register(User user) {
        return repo.save(user);  // no password hashing
    }

    public boolean login(String email, String password) {
        User user = repo.findByEmail(email);
        return user != null && user.getPassword().equals(password);
    }
}
