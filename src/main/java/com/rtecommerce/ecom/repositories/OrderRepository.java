package com.rtecommerce.ecom.repositories;

import com.rtecommerce.ecom.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
