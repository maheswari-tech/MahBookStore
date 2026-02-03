package com.MahBookStore.backend.service.impl;

import com.MahBookStore.backend.dto.UserDTO;
import com.MahBookStore.backend.entity.User;
import com.MahBookStore.backend.exception.ResourceNotFoundException;
import com.MahBookStore.backend.repository.UserRepository;
import com.MahBookStore.backend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Collections;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDTO registerUser(UserDTO dto, String password) {
        User user = new User();
        user.setEmail(dto.getEmail());
        user.setFullName(dto.getFullName());
        user.setAge(dto.getAge());
        user.setPassword(password); // Will be encrypted in Phase 2
        user.setRoles(Collections.singleton("ROLE_USER"));
        userRepository.save(user);
        return dto;
    }

    @Override
    public UserDTO getUserByEmail(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User", "email", email));
        UserDTO dto = new UserDTO();
        dto.setEmail(user.getEmail());
        dto.setFullName(user.getFullName());
        dto.setAge(user.getAge());
        return dto;
    }
}