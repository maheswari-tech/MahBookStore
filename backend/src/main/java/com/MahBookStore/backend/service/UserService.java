package com.MahBookStore.backend.service;


import com.MahBookStore.backend.dto.UserDTO;

public interface UserService {
    UserDTO registerUser(UserDTO userDTO, String password);
    UserDTO getUserByEmail(String email);
   
}