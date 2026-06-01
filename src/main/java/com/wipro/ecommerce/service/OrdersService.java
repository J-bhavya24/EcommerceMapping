package com.wipro.ecommerce.service;
import com.wipro.ecommerce.entity.Orders;
import java.util.List;


public interface OrdersService {

	    Orders addOrder(Orders order);
	    Orders updateOrder(Orders order);
	    void deleteOrder(Long id);
	    Orders getById(Long id);
	    List<Orders> getAllOrders();
	}