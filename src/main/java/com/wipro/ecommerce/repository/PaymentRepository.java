package com.wipro.ecommerce.repository;


import com.wipro.ecommerce.entity.Payment;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PaymentRepository extends JpaRepository<Payment, Long> {

	    public List<Payment> findByStatus(String status);

	    public List<Payment> findByMode(String mode);
}