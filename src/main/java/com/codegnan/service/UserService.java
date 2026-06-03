package com.codegnan.service;

import java.util.List;

import com.codegnan.model.User;

public interface UserService {
	public User save(User user);
	
	public User findById(Integer userId);
	public User update(Integer userId,User user);
	public void deleteUser(Integer userId);
	List<User> findAllUsers();

}
