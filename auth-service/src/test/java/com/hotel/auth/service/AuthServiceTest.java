package com.hotel.auth.service;

import com.hotel.auth.entity.UserCredential;
import com.hotel.auth.repository.UserCredentialRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AuthServiceTest {

    @Mock
    private UserCredentialRepository repository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private JwtService jwtService;

    @InjectMocks
    private AuthService authService;

    @Test
    public void testSaveUser() {
        UserCredential user = new UserCredential(1L, "John", "john@example.com", "password123", "ROLE_CUSTOMER");
        when(passwordEncoder.encode(anyString())).thenReturn("encodedPassword");
        when(repository.save(any(UserCredential.class))).thenReturn(user);

        String response = authService.saveUser(user);

        assertEquals("user added to the system", response);
        verify(repository, times(1)).save(user);
        verify(passwordEncoder, times(1)).encode("password123");
    }

    @Test
    public void testGenerateToken() {
        String username = "John";
        when(jwtService.generateToken(username)).thenReturn("mockToken");

        String token = authService.generateToken(username);

        assertEquals("mockToken", token);
        verify(jwtService, times(1)).generateToken(username);
    }
}
