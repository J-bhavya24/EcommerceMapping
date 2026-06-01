package com.wipro.ecommerce.service;


import com.wipro.ecommerce.entity.Payment;
import java.util.List;

public interface PaymentService {
	

    public Payment addPayment(Payment payment);
    public Payment updatePayment(Payment payment);
    public void deletePayment(Long id);
    public Payment getById(Long id);
    public List<Payment> getAllPayments();


}
