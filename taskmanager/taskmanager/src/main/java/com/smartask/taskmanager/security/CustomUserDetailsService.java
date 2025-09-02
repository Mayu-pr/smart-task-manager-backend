package com.smartask.taskmanager.security;

import java.util.Collections;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

import com.smartask.taskmanager.entity.User;
import com.smartask.taskmanager.repository.UserRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService {
    @Autowired private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String userName) {
        System.out.println("🔍 Loading user: " + userName);
        User user = userRepository.findByUserName(userName).orElseThrow();
        return new org.springframework.security.core.userdetails.User(
            user.getUserName(), user.getPassWord(),
            Collections.singletonList(new SimpleGrantedAuthority(user.getRole()))
            
        );
    }
}
