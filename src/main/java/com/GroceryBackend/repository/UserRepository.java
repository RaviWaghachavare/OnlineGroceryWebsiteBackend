package com.GroceryBackend.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.GroceryBackend.model.User;

	public interface UserRepository extends JpaRepository<User, Long> {
	    User findByEmail(String email);
	}


