package com.ecom.backend.E_Commerce.controller;

import com.ecom.backend.E_Commerce.dto.OrderDTO;
import com.ecom.backend.E_Commerce.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping("/place")
    public String placeOrder(Authentication auth) {
        return orderService.placeOrder(auth.getName());
    }

    @GetMapping
    public List<OrderDTO> getOrders(Authentication auth) {
        return orderService.getUserOrders(auth.getName());
    }
}
