package com.wipro.ecommerce.repository;

import com.wipro.ecommerce.entity.Product;

 

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;


public interface ProductRepository extends JpaRepository<Product, Long> {
	

	    List<Product> findByCategory(String category);

	    List<Product> findByPriceGreaterThan(double price);

	    List<Product> findByPriceLessThan(double price);
	}

