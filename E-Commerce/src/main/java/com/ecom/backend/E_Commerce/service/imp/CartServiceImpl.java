package com.ecom.backend.E_Commerce.service.imp;

import com.ecom.backend.E_Commerce.dto.CartDTO;
import com.ecom.backend.E_Commerce.dto.CartItemDTO;
import com.ecom.backend.E_Commerce.entity.Cart;
import com.ecom.backend.E_Commerce.entity.CartItem;
import com.ecom.backend.E_Commerce.entity.Product;
import com.ecom.backend.E_Commerce.entity.User;
import com.ecom.backend.E_Commerce.repository.CartItemRepository;
import com.ecom.backend.E_Commerce.repository.CartRepository;
import com.ecom.backend.E_Commerce.repository.ProductRepository;
import com.ecom.backend.E_Commerce.repository.UserRepository;
import com.ecom.backend.E_Commerce.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CartServiceImpl implements CartService {

    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    @Override
    public CartDTO getCart(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Cart cart = cartRepository.findByUser(user)
                .orElseGet(() -> {
                    Cart newCart = new Cart();
                    newCart.setUser(user);
                    newCart.setItems(new ArrayList<>());
                    return cartRepository.save(newCart);
                });

        return mapToDTO(cart);
    }

    @Override
    public String addToCart(String email, Long productId, Integer quantity) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        Cart cart = cartRepository.findByUser(user)
                .orElseGet(() -> {
                    Cart newCart = new Cart();
                    newCart.setUser(user);
                    newCart.setItems(new ArrayList<>());
                    return cartRepository.save(newCart);
                });

        CartItem item = new CartItem();
        item.setCart(cart);
        item.setProduct(product);
        item.setQuantity(quantity);

        cartItemRepository.save(item);

        return "Item added to cart";
    }

    @Override
    public String updateCartItem(Long cartItemId, Integer quantity) {

        CartItem item = cartItemRepository.findById(cartItemId)
                .orElseThrow(() -> new RuntimeException("Cart item not found"));

        item.setQuantity(quantity);
        cartItemRepository.save(item);

        return "Cart updated";
    }

    @Override
    public String removeCartItem(Long cartItemId) {

        cartItemRepository.deleteById(cartItemId);
        return "Item removed";
    }

    private CartDTO mapToDTO(Cart cart) {

        CartDTO dto = new CartDTO();
        dto.setUserId(cart.getUser().getId());

        dto.setItems(cart.getItems().stream().map(item -> {
            CartItemDTO ci = new CartItemDTO();
            ci.setProductId(item.getProduct().getId());
            ci.setProductName(item.getProduct().getName());
            ci.setPrice(item.getProduct().getPrice());
            ci.setQuantity(item.getQuantity());
            return ci;
        }).collect(Collectors.toList()));

        double total = dto.getItems().stream()
                .mapToDouble(i -> i.getPrice() * i.getQuantity())
                .sum();

        dto.setTotalAmount(total);

        return dto;
    }
}