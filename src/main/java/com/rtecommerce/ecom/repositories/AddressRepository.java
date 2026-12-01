package com.rtecommerce.ecom.repositories;

import com.rtecommerce.ecom.model.Address;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AddressRepository extends JpaRepository<Address, Long> {
}
