package com.ecom.backend.E_Commerce.service;

import com.ecom.backend.E_Commerce.dto.RegisterRequest;
import com.ecom.backend.E_Commerce.dto.UserDTO;

import java.util.List;

public interface UserService {

    UserDTO registerUser(RegisterRequest request);

    List<UserDTO> getAllUsers();

    UserDTO getUserById(Long id);
}
