package com.ecom.backend.E_Commerce.service;

import com.ecom.backend.E_Commerce.dto.ProductDTO;

import java.util.List;

public interface ProductService {
    ProductDTO addProduct(ProductDTO dto);
    ProductDTO updateProduct(Long id, ProductDTO dto);
    void toggleProduct(Long id);

    List<ProductDTO> getAllProducts();
    List<ProductDTO> getAvailableProducts();
}
