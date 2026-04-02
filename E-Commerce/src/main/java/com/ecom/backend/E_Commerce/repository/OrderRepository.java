package com.ecom.backend.E_Commerce.repository;

import com.ecom.backend.E_Commerce.entity.Order;
import com.ecom.backend.E_Commerce.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByUser(User user);
}
