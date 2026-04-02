package com.ecom.backend.E_Commerce.controller;

import com.ecom.backend.E_Commerce.dto.CartDTO;
import com.ecom.backend.E_Commerce.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    @GetMapping
    public CartDTO getCart(Authentication authentication) {
        return cartService.getCart(authentication.getName());
    }

    @PostMapping("/add")
    public String addToCart(Authentication auth, @RequestParam Long productId, @RequestParam Integer quantity) {
        return cartService.addToCart(auth.getName(), productId, quantity);
    }

    @PutMapping("/update")
    public String updateCart(@RequestParam Long cartItemId, @RequestParam Integer quantity) {
        return cartService.updateCartItem(cartItemId, quantity);
    }

    @DeleteMapping("/remove/{id}")
    public String removeItem(@PathVariable Long id) {
        return cartService.removeCartItem(id);
    }
}
