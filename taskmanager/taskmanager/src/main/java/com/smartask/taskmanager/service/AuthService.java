package com.smartask.taskmanager.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.smartask.taskmanager.dto.AuthRequest;
import com.smartask.taskmanager.entity.User;
import com.smartask.taskmanager.repository.UserRepository;

@Service
public class AuthService {
    @Autowired private UserRepository userRepository;
    @Autowired private PasswordEncoder encoder;

    public String register(AuthRequest req) {
        User user = new User();
        user.setUserName(req.getUserName());
        
        user.setPassWord(encoder.encode(req.getPassWord()));
        user.setRole("ROLE_USER");
        userRepository.save(user);
        return "User registered";
    }
}

