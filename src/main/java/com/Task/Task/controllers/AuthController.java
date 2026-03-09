package com.Task.Task.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Task.Task.dtos.Authdto;
import com.Task.Task.response.LoginResponse;
import com.Task.Task.services.AuthService;

@RestController
@RequestMapping("/auth")
public class AuthController {
	
	@Autowired 
	private AuthService authService;
	
	@PostMapping("/login")
	public LoginResponse loginResponse (@RequestBody Authdto authdto) {
		return authService.loginResponse(authdto);
	}

}
