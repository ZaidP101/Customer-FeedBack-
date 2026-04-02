package com.ecom.backend.E_Commerce.dto;

import lombok.Data;

import java.util.List;

@Data
public class CartDTO {

    private Long userId;
    private List<CartItemDTO> items;
    private Double totalAmount;
}
