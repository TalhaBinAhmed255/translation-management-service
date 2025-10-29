package com.digitaltolk.translationmanagementservice.controller;
import com.digitaltolk.translationmanagementservice.jwt.JwtRequest;
import com.digitaltolk.translationmanagementservice.jwt.JwtResponse;
import com.digitaltolk.translationmanagementservice.jwt.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    public AuthenticationManager authManager;

    @Autowired
    public JwtUtil jwtUtil;

    @PostMapping("/login")
    public JwtResponse login(@RequestBody JwtRequest request) throws Exception {
        try {
            authManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
            );
        } catch (AuthenticationException e) {
            throw new Exception("Invalid credentials");
        }

        final String token = jwtUtil.generateToken(request.getUsername());
        return new JwtResponse(token);
    }
}
