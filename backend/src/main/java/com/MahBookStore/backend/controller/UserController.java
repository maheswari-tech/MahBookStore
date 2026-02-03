package com.MahBookStore.backend.controller;

import com.MahBookStore.backend.dto.UserDTO;
import com.MahBookStore.backend.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@Tag(name = "User Management", description = "Endpoints for user profiles")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/{email}")
    @Operation(summary = "Get user profile", description = "Fetch user details using their email address")
    public ResponseEntity<UserDTO> getUserProfile(@PathVariable String email) {
        return ResponseEntity.ok(userService.getUserByEmail(email));
    }
}
