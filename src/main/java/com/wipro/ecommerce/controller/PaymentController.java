package com.wipro.ecommerce.controller;

import com.wipro.ecommerce.entity.Payment;
import com.wipro.ecommerce.service.PaymentService;
import com.wipro.ecommerce.repository.PaymentRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/payments")
public class PaymentController {

	    @Autowired
	    private PaymentService service;

	    @Autowired
	    private PaymentRepository repo;

	    @PostMapping("/add")
	    public Payment add(@RequestBody Payment payment) {
	        return service.addPayment(payment);
	    }

	    @GetMapping("/all")
	    public List<Payment> getAll() {
	        return service.getAllPayments();
	    }

	    @GetMapping("/status/{status}")
	    public List<Payment> byStatus(@PathVariable String status) {
	        return repo.findByStatus(status);
	    }

	    @GetMapping("/amount/{amount}")
	    public List<Payment> greater(@PathVariable double amount) {
	        return repo.findByAmountGreaterThan(amount);
	    }
}



