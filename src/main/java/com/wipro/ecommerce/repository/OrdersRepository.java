package com.wipro.ecommerce.repository;


import com.wipro.ecommerce.entity.Orders;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
public interface OrdersRepository extends JpaRepository<Orders, Long> {

	 

	    List<Orders> findByStatus(String status);

	    List<Orders> findByTotalAmountGreaterThan(double amount);
	}
