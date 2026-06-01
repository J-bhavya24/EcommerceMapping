package com.wipro.ecommerce.controller;

import com.wipro.ecommerce.entity.Product;

import com.wipro.ecommerce.service.ProductService;
import com.wipro.ecommerce.repository.ProductRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")

public class ProductController {
	 

	    @Autowired
	    private ProductService service;

	    @Autowired
	    private ProductRepository repo;

	    // ✅ INSERT
	    @PostMapping("/add")
	    public Product addProduct(@RequestBody Product product) {
	        return service.addProduct(product);
	    }

	    // ✅ UPDATE
	    @PutMapping("/update")
	    public Product updateProduct(@RequestBody Product product) {
	        return service.updateProduct(product);
	    }

	    // ✅ DELETE
	    @DeleteMapping("/delete/{id}")
	    public String deleteProduct(@PathVariable Long id) {
	        service.deleteProduct(id);
	        return "Deleted Successfully";
	    }

	    // ✅ findById
	    @GetMapping("/{id}")
	    public Product getProduct(@PathVariable Long id) {
	        return service.getById(id);
	    }

	    // ✅ findAll sorted
	    @GetMapping("/all")
	    public List<Product> getAllProducts() {
	        return service.getAllProducts();
	    }

	    // ✅ findBy property
	    @GetMapping("/category/{category}")
	    public List<Product> getByCategory(@PathVariable String category) {
	        return repo.findByCategory(category);
	    }

	    // ✅ GreaterThan
	    @GetMapping("/price/greater/{price}")
	    public List<Product> getGreater(@PathVariable double price) {
	        return repo.findByPriceGreaterThan(price);
	    }

	    // ✅ LessThan
	    @GetMapping("/price/less/{price}")
	    public List<Product> getLess(@PathVariable double price) {
	        return repo.findByPriceLessThan(price);
	    }
	}

