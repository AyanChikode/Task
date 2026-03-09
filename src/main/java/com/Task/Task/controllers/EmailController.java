package com.Task.Task.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Task.Task.dtos.Emaildto;
import com.Task.Task.dtos.VerifyEmailOtpDto;
import com.Task.Task.response.EmailResponse;
import com.Task.Task.services.EmailService;
import com.Task.Task.services.VerifyOtpService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/auth")
public class EmailController {

	@Autowired
	private EmailService emailService;
	
	@Autowired
	private VerifyOtpService verifyOtpService;

	
	@PostMapping("/email-send")
	public ResponseEntity<EmailResponse> sendMail( @RequestBody Emaildto emaildto) {
		
		EmailResponse emailResponse = emailService.sendEmail(emaildto);
		
		return ResponseEntity.ok(emailResponse);
	}

	
	
	
	@PostMapping("/verify-email-otp")
	public EmailResponse verifyEmailOtp(@Valid @RequestBody VerifyEmailOtpDto
			verifyEmailOtpDto) {
		
		return verifyOtpService.verifyEmailOtp(verifyEmailOtpDto);
	}

}
