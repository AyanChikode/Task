package com.Task.Task.servicesIMPL;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Task.Task.dtos.VerifyEmailOtpDto;
import com.Task.Task.entities.User;
import com.Task.Task.exception.ResourceNotFoundException;
import com.Task.Task.repositories.UserRepository;
import com.Task.Task.response.EmailResponse;
import com.Task.Task.response.LoginResponse;
import com.Task.Task.services.VerifyOtpService;

@Service
public class VerifyEmailOtpIMPL implements VerifyOtpService {

	@Autowired
	private UserRepository userRepository;

	@Override
	public EmailResponse verifyEmailOtp(VerifyEmailOtpDto verifyEmailOtpDto) {
		User user  = userRepository.findByEmail(verifyEmailOtpDto.getEmail()).orElseThrow(()->
		new ResourceNotFoundException("Email Not Exist..." ));

		if(user.getEmailOtp()!=verifyEmailOtpDto.getOtp()) {
			throw new RuntimeException("Invalid Otp....");
		}
		user.setEmailVerify(true);
		
		userRepository.save(user);
		EmailResponse response = new EmailResponse();
		try {
			response.setSuccess(true);
			response.setMessage("Email Verified SuccessFully....");
		} catch (Exception e) {
			response.setSuccess(false);
			response.setMessage("Email Verified unsuccessFully....");
		}
		
		
		return response;
	}
	
	

}
