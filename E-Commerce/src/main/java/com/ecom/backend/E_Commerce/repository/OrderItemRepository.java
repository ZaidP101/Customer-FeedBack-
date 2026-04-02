package com.ecom.backend.E_Commerce.repository;

import com.ecom.backend.E_Commerce.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
}
