package com.Task.Task.services;

import com.Task.Task.dtos.Emaildto;
import com.Task.Task.response.EmailResponse;

public interface EmailService {

	EmailResponse sendEmail (Emaildto emaildto);
	
}
