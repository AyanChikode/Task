package com.Task.Task.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Task.Task.dtos.Userdto;
import com.Task.Task.entities.Task;
import com.Task.Task.entities.User;
import com.Task.Task.services.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/auth")
@CrossOrigin
public class UserController {
	
	
	@Autowired
	private UserService userService;
	
	@PostMapping("/register")
	public ResponseEntity<User> SaveUserInEntity(@Valid @RequestBody Userdto userdto){
		User user = new User();
		
		user.setName(userdto.getName());
		user.setEmail(userdto.getEmail());
		user.setMoblieNo(userdto.getMoblieNo());
		user.setPassword(userdto.getPassword());
		
		User userTask = userService.saveUser(user);
		
		return new ResponseEntity<>(userTask, HttpStatus.CREATED);
	}
	
}
