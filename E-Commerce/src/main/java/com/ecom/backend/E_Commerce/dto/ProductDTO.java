package com.ecom.backend.E_Commerce.dto;

import lombok.Data;

@Data
public class ProductDTO {

    private Long id;
    private String name;
    private Double price;
    private Integer quantity;
    private Boolean enabled;
}
