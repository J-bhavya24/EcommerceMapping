package com.wipro.ecommerce.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wipro.ecommerce.entity.Orders;
import com.wipro.ecommerce.repository.OrdersRepository;

@Service
public class OrdersServiceImpl implements OrdersService {
	

	 @Autowired
	 private OrdersRepository repo;


	@Override
	public Orders addOrder(Orders order) {
		// TODO Auto-generated method stub
		return repo.save(order);
	}

	@Override
	public Orders updateOrder(Orders order) {
		// TODO Auto-generated method stub
		return repo.save(order);
	}

	@Override
	public void deleteOrder(Long id) {
		
		repo.deleteById(id);
		// TODO Auto-generated method stub
		
	}

	@Override
	public Orders getById(Long id) {
		// TODO Auto-generated method stub
		return repo.findById(id).orElse(null);
	}

	@Override
	public List<Orders> getAllOrders() {
		// TODO Auto-generated method stub
		return repo.findAll();
	}

}
