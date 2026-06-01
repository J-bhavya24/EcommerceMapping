package com.wipro.ecommerce.service;

import java.util.List;


import com.wipro.ecommerce.entity.User;

public interface UserService {
	

	User addUser(User user);
    User updateUser(User user);
    void deleteUser(Long id);
    User getById(Long id);
    List<User> getAllUsers();


}


