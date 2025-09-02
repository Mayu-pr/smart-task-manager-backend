
package com.smartask.taskmanager.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.smartask.taskmanager.dto.AuthRequest;
import com.smartask.taskmanager.dto.AuthResponse;
import com.smartask.taskmanager.security.CustomUserDetailsService;
import com.smartask.taskmanager.security.JwtUtil;
import com.smartask.taskmanager.service.AuthService;
import org.springframework.web.bind.annotation.PostMapping;


@RestController
@RequestMapping("/auth")
public class AuthController {
    @Autowired private AuthenticationManager authenticationManager;
    @Autowired private CustomUserDetailsService userDetailsService;
    @Autowired private JwtUtil jwtUtil;
    @Autowired private AuthService authService;

    
   @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody AuthRequest request){
        return ResponseEntity.ok(authService.register(request));
    }

    
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login (@RequestBody AuthRequest req){
        authenticationManager.authenticate(
         new UsernamePasswordAuthenticationToken(req.getUserName(), req.getPassWord()));
            String token= jwtUtil.generateToken(req.getUserName());
            return ResponseEntity.ok(new AuthResponse(token));
}

}
