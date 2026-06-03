package com.codegnan.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.codegnan.model.User;
import com.codegnan.repository.UserRepository;
@Service
public class UserServiceImpl implements UserService {
	@Autowired
	private UserRepository repo;

	@Override
	public User save(User user) {
		// TODO Auto-generated method stub
		return repo.save(user);
	}

	@Override
	public User findById(Integer userId) {
		// TODO Auto-generated method stub
		return repo.findById(userId).orElseThrow(()->new RuntimeException("User Not Found In DB"));
	}

	@Override
	public User update(Integer userId, User user) {
		// TODO Auto-generated method stub
		User use = findById(userId);
		use.setFirstName(user.getFirstName());
		use.setLastName(user.getLastName());
		use.setEmail(user.getEmail());
		use.setPhone(user.getPhone());
		repo.save(use);
		
		return use;
	}

	@Override
	public void deleteUser(Integer userId) {
	//	repo.deleteById(userId);
		User dbuser = findById(userId);
		repo.deleteById(dbuser.getUserId());
		
	}

	@Override
	public List<User> findAllUsers() {
		// TODO Auto-generated method stub
		return repo.findAll();
	}

}
