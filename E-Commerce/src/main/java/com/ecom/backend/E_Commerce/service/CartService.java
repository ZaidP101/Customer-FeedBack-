package com.ecom.backend.E_Commerce.service;

import com.ecom.backend.E_Commerce.dto.CartDTO;

public interface CartService {

    CartDTO getCart(String email);

    String addToCart(String email, Long productId, Integer quantity);
    String updateCartItem(Long cartItemId, Integer quantity);
    String removeCartItem(Long cartItemId);
}
