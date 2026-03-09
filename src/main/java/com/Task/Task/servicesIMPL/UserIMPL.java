package com.Task.Task.servicesIMPL;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Task.Task.entities.User;
import com.Task.Task.exception.DuplicateResourceException;
import com.Task.Task.repositories.UserRepository;
import com.Task.Task.services.UserService;

@Service
public class UserIMPL implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public User saveUser(User user) {

        if(userRepository.findByEmail(user.getEmail()).isPresent()) {
            throw new DuplicateResourceException("Email already exists");
        }

        return userRepository.save(user);
    }
}