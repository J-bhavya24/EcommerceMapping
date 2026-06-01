package com.wipro.ecommerce.service;

import com.wipro.ecommerce.entity.Product;

import java.util.List;
 

	public interface ProductService {

	public Product addProduct(Product product);     // INSERT

	public Product updateProduct(Product product);  // UPDATE

	public void deleteProduct(Long id);             // DELETE

	public Product getById(Long id);                // findById

	public List<Product> getAllProducts();       // findAll sorted

}
