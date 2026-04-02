package com.ecom.backend.E_Commerce.repository;

import com.ecom.backend.E_Commerce.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByEnabledTrue();
}
