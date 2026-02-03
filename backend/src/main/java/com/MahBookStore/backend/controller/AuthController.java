package com.MahBookStore.backend.controller;

import com.MahBookStore.backend.dto.UserDTO;
import com.MahBookStore.backend.security.JwtTokenProvider;
import com.MahBookStore.backend.service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:3000")
public class AuthController {

    @Autowired private AuthenticationManager authenticationManager;
    @Autowired private UserService userService;
    @Autowired private PasswordEncoder passwordEncoder;
    @Autowired private JwtTokenProvider jwtTokenProvider;

    @PostMapping("/signup")
    public ResponseEntity<?> register(@RequestBody UserDTO userDTO) {
        userService.registerUser(
            userDTO,
            passwordEncoder.encode(userDTO.getPassword())
        );
        return ResponseEntity.ok("User Registered Successfully");
    }
   
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> request) {
        Authentication authentication = authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(
                request.get("email"),
                request.get("password")
            )
        );

        String token = jwtTokenProvider.generateToken(request.get("email"));

        return ResponseEntity.ok(Map.of("token", token));
    }
}
