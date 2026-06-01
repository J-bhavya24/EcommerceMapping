package com.wipro.ecommerce.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wipro.ecommerce.entity.Payment;
import com.wipro.ecommerce.repository.PaymentRepository;

@Service
public class PaymentServiceImpl implements PaymentService {
	

    @Autowired
    private PaymentRepository repo;


	@Override
	public Payment addPayment(Payment payment) {
		// TODO Auto-generated method stub
		return repo.save(payment);
	}

	@Override
	public Payment updatePayment(Payment payment) {
		// TODO Auto-generated method stub
		return repo.save(payment);
	}

	@Override
	public void deletePayment(Long id) {
		
		repo.deleteById(id);
		// TODO Auto-generated method stub
		
	}

	@Override
	public Payment getById(Long id) {
		// TODO Auto-generated method stub
		return repo.findById(id).orElse(null);
	}

	@Override
	public List<Payment> getAllPayments() {
		// TODO Auto-generated method stub
		return repo.findAll();
 
	}

}
