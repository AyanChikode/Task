package com.Task.Task.services;

import com.Task.Task.dtos.VerifyEmailOtpDto;
import com.Task.Task.response.EmailResponse;


public interface VerifyOtpService {

	EmailResponse verifyEmailOtp(VerifyEmailOtpDto verifyEmailOtpDto);
}
