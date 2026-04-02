package com.ecom.backend.E_Commerce.dto;

import lombok.Data;

import java.util.List;

@Data
public class OrderDTO {

    private Long orderId;
    private List<OrderItemDTO> items;
    private Double totalAmount;
    private String createdAt;
}
