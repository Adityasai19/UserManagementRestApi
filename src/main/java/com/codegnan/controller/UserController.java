package com.codegnan.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.codegnan.model.User;
import com.codegnan.service.UserService;

@RestController
@RequestMapping("/api/users")
public class UserController {
	
	private static final Logger Lag = LoggerFactory.getLogger(UserController.class);
	@Autowired
	private UserService userService;
	
	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)//201
	public User createUser(@RequestBody User user) {
		Lag.info("User Controller::createUser {}",user.getEmail());
		return userService.save(user);
	}
	@GetMapping("/{userId}")
	@ResponseStatus(HttpStatus.OK)//200
	public User retriveUser(@PathVariable Integer userId) {
		Lag.info("User Controller::retriveUser for{}",userId);
		return userService.findById(userId);
	}
	
	@GetMapping
	@ResponseStatus(HttpStatus.OK)//200
	public List<User> fetchAll(){
		Lag.info("User Controller:: fetchAll users called");
		return userService.findAllUsers();
	}
	@PutMapping("/{userId}")
	@ResponseStatus(HttpStatus.OK)//200
	public User updateUser(@PathVariable Integer userId,@RequestBody User user) {
		Lag.info("User Controller::update User for {}{}",userId,user.getEmail());
		return userService.update(userId, user);
	}
	@DeleteMapping("/{userId}")
	@ResponseStatus(HttpStatus.NO_CONTENT)//201
	public void deleteUser(@PathVariable Integer userId) {
		Lag.info("User Controller:: deleteUser for{}",userId);
		 userService.deleteUser(userId);
	}

}
