package com.Task.Task.services;

import com.Task.Task.dtos.Authdto;
import com.Task.Task.response.LoginResponse;

public interface AuthService {
	
	LoginResponse loginResponse (Authdto authdto);

}
