package com.wipro.ecommerce.controller;


import com.wipro.ecommerce.entity.Orders;
import com.wipro.ecommerce.service.OrdersService;
import com.wipro.ecommerce.repository.OrdersRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")

public class OrdersController {
	 

	    @Autowired
	    private OrdersService service;

	    @Autowired
	    private OrdersRepository repo;

	    @PostMapping("/add")
	    public Orders add(@RequestBody Orders order) {
	        return service.addOrder(order);
	    }

	    @GetMapping("/all")
	    public List<Orders> getAll() {
	        return service.getAllOrders();
	    }

	    @GetMapping("/status/{status}")
	    public List<Orders> byStatus(@PathVariable String status) {
	        return repo.findByStatus(status);
	    }

	    @GetMapping("/amount/{amount}")
	    public List<Orders> greater(@PathVariable double amount) {
	        return repo.findByTotalAmountGreaterThan(amount);
	    }
	}


