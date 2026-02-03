package com.MahBookStore.backend.repository;


import com.MahBookStore.backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    // Custom query to find user by email for Authentication
    Optional<User> findByEmail(String email);
    
    // Check if email already exists during Signup
    Boolean existsByEmail(String email);
}