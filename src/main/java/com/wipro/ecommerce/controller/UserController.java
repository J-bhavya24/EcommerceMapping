package com.wipro.ecommerce.controller;


import com.wipro.ecommerce.entity.User;
import com.wipro.ecommerce.service.UserService;
import com.wipro.ecommerce.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")

public class UserController  {

	    @Autowired
	    private UserService service;

	    @Autowired
	    private UserRepository repo;

	    // INSERT
	    @PostMapping("/add")
	    public User addUser(@RequestBody User user) {
	        return service.addUser(user);
	    }

	    // UPDATE
	    @PutMapping("/update")
	    public User updateUser(@RequestBody User user) {
	        return service.updateUser(user);
	    }

	    // DELETE
	    @DeleteMapping("/delete/{id}")
	    public String deleteUser(@PathVariable Long id) {
	        service.deleteUser(id);
	        return "User Deleted";
	    }

	    // findById
	    @GetMapping("/{id}")
	    public User getUser(@PathVariable Long id) {
	        return service.getById(id);
	    }

	    // findAll
	    @GetMapping("/all")
	    public List<User> getAllUsers() {
	        return service.getAllUsers();
	    }

	    // finder methods
	    @GetMapping("/city/{city}")
	    public List<User> byCity(@PathVariable String city) {
	        return repo.findByCity(city);
	    }

	    @GetMapping("/email/{email}")
	    public User byEmail(@PathVariable String email) {
	        return repo.findByEmail(email);
	    }
	}

	
