package com.wipro.ecommerce.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.wipro.ecommerce.entity.Product;
import com.wipro.ecommerce.repository.ProductRepository;

@Service
public class ProductServiceImpl implements ProductService {
	

	@Autowired
    private ProductRepository repo;


	@Override
	public Product addProduct(Product product) {
		// TODO Auto-generated method stub
		return repo.save(product);
	}

	@Override
	public Product updateProduct(Product product) {
		// TODO Auto-generated method stub
		return repo.save(product);
	}

	@Override
	public void deleteProduct(Long id) {
		
		repo.deleteById(id);
		// TODO Auto-generated method stub
		
	}

	@Override
	public Product getById(Long id) {
		// TODO Auto-generated method stub
		return repo.findById(id).orElse(null);
	}

	@Override
	public List<Product> getAllProducts() {
		// TODO Auto-generated method stub
		return repo.findAll(Sort.by(Sort.Direction.ASC, "price"));
	}

}
