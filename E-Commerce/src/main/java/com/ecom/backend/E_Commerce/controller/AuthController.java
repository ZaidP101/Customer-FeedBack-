package com.ecom.backend.E_Commerce.controller;

import com.ecom.backend.E_Commerce.Auth.JwtUtil;
import com.ecom.backend.E_Commerce.dto.AuthResponse;
import com.ecom.backend.E_Commerce.dto.LoginRequest;
import com.ecom.backend.E_Commerce.dto.RegisterRequest;
import com.ecom.backend.E_Commerce.dto.UserDTO;
import com.ecom.backend.E_Commerce.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final UserService userService;

    @PostMapping("/register")
    public UserDTO register(@RequestBody RegisterRequest request) {
        return userService.registerUser(request);
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request) {

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        String token = jwtUtil.generateToken(request.getEmail());

        return new AuthResponse(token, "Login successful");
    }
}
