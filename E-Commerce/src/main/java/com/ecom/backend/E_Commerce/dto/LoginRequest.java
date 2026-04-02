package com.ecom.backend.E_Commerce.dto;

import lombok.Data;

@Data
public class LoginRequest {

    private String email;
    private String password;
}
