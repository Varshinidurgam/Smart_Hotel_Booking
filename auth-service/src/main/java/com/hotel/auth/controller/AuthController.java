package com.hotel.auth.controller;

import com.hotel.auth.dto.AuthRequest;
import com.hotel.auth.entity.UserCredential;
import com.hotel.auth.service.AuthService;
import jakarta.validation.Valid;
import java.util.Map;
import java.util.HashMap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private static final Logger log = LoggerFactory.getLogger(AuthController.class);
    @Autowired
    private AuthService service;

    @Autowired
    private AuthenticationManager authenticationManager;

    @PostMapping("/register")
    public Map<String, String> addNewUser(@RequestBody @Valid UserCredential user) {
        String result = service.saveUser(user);
        Map<String, String> response = new HashMap<>();
        response.put("message", result);
        return response;
    }

    @PostMapping("/token")
    public Map<String, String> getToken(@RequestBody @Valid AuthRequest authRequest) {
        log.info("Token request for user: {}", authRequest.getUsername());
        try {
            Authentication authenticate = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(authRequest.getUsername(), authRequest.getPassword()));
            if (authenticate.isAuthenticated()) {
                String token = service.generateToken(authRequest.getUsername());
                Map<String, String> response = new HashMap<>();
                response.put("token", token);
                log.info("Token generated successfully for user: {}", authRequest.getUsername());
                return response;
            } else {
                log.error("Authentication failed for user: {}", authRequest.getUsername());
                Map<String, String> error = new HashMap<>();
                error.put("error", "Authentication failed");
                return error;
            }
        } catch (Exception e) {
            log.error("Exception during token generation: {}", e.getMessage());
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return error;
        }
    }

    @GetMapping("/validate")
    public String validateToken(@RequestParam("token") String token) {
        service.validateToken(token);
        return "Token is valid";
    }
}
