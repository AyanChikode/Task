package com.Task.Task.servicesIMPL;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.Task.Task.dtos.Emaildto;
import com.Task.Task.entities.User;
import com.Task.Task.exception.ResourceNotFoundException;
import com.Task.Task.repositories.UserRepository;
import com.Task.Task.response.EmailResponse;
import com.Task.Task.services.EmailService;
import com.Task.Task.services.GenerateOtp;

@Service
public class EmailIMPL implements EmailService {
	
	/**
	 * @param to
	 * @param subject
	 * @param message
	 */
	@Autowired
	private JavaMailSender mailSender;
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private GenerateOtp generateOtp;
	
		@Override
		public EmailResponse sendEmail(Emaildto emaildto) {
			
			EmailResponse emailResponse = new EmailResponse();
			
			int otp = generateOtp.generateRandomOtp();
			
			User user = userRepository.findByEmail(emaildto.getTo()).orElseThrow(()->
				new ResourceNotFoundException("This Email not exist"+emaildto.getTo()));
			
			
			user.setEmailOtp(otp);
			userRepository.save(user);
			
			
			try {
				

				// TODO Auto-generated method stub
				SimpleMailMessage mail = new SimpleMailMessage();
				mail.setTo(emaildto.getTo());
				mail.setSubject("Send OTP");
				mail.setText("Your email Verification OTP is:"+otp);
				
				mailSender.send(mail);
				emailResponse.setMessage("Email Send Successfully...");
				emailResponse.setSuccess(true);
			} catch (Exception e) {
				
				emailResponse.setMessage("Email Send Successfully...");
				emailResponse.setSuccess(false);
				
			}
			return emailResponse;
		}
		
		
	

}
