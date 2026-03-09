package com.Task.Task.servicesIMPL;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Task.Task.dtos.Authdto;
import com.Task.Task.entities.User;
import com.Task.Task.exception.ResourceNotFoundException;
import com.Task.Task.repositories.UserRepository;
import com.Task.Task.response.LoginResponse;
import com.Task.Task.services.AuthService;

@Service
public class AuthIMPL implements AuthService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public LoginResponse loginResponse(Authdto authdto) {

        User user = userRepository.findByEmail(authdto.getEmail())
                .orElseThrow(() -> new ResourceNotFoundException("User not found with this email"));

        if (!user.getPassword().equals(authdto.getPassword())) {
            throw new RuntimeException("Invalid Password");
        }

        return new LoginResponse(user.getEmail(), "Login Successful");
    }
}