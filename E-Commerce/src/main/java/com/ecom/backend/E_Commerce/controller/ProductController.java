package com.ecom.backend.E_Commerce.controller;

import com.ecom.backend.E_Commerce.dto.ProductDTO;
import com.ecom.backend.E_Commerce.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {
    // all for admin
    private final ProductService productService;

    @PostMapping
    public ProductDTO addProduct(@RequestBody ProductDTO dto) {
        return productService.addProduct(dto);
    }

    @PutMapping("/{id}")
    public ProductDTO updateProduct(@PathVariable Long id, @RequestBody ProductDTO dto) {
        return productService.updateProduct(id, dto);
    }

    @GetMapping("/available")
    public List<ProductDTO> getAvailableProducts() {
        return productService.getAvailableProducts();
    }

    @GetMapping("/all")
    public List<ProductDTO> getAllProducts() {
        return productService.getAllProducts();
    }

    @PatchMapping("/{id}/toggle")
    public String toggleProduct(@PathVariable Long id) {
        productService.toggleProduct(id);
        return "Product status updated";
    }
}
