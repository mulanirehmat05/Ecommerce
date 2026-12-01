package com.rtecommerce.ecom.repositories;

import com.rtecommerce.ecom.model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
}
