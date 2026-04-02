package com.ecom.backend.E_Commerce.service;

import com.ecom.backend.E_Commerce.dto.OrderDTO;

import java.util.List;

public interface OrderService {

    String placeOrder(String email);

    List<OrderDTO> getUserOrders(String email);
}
