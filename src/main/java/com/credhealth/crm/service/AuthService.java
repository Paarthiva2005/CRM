package com.credhealth.crm.service;

import com.credhealth.crm.dto.LoginRequest;
import com.credhealth.crm.dto.LoginData;
import com.credhealth.crm.entity.User;
import com.credhealth.crm.repository.UserRepository;
import com.credhealth.crm.security.JwtService;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final JwtService jwtService;

    public AuthService(AuthenticationManager authenticationManager,
                       UserRepository userRepository,
                       JwtService jwtService) {
        this.authenticationManager = authenticationManager;
        this.userRepository = userRepository;
        this.jwtService = jwtService;
    }

    public LoginData login(LoginRequest request) {
        String email = request.email().trim().toLowerCase();

        // Throws BadCredentialsException (wrong email/password)
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(email, request.password()));

        User user = findUserByEmail(email);
        String token = jwtService.generateToken(user);

        return new LoginData(true, token, user.getEmail(), user.getName());
    }

    private User findUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
    }
}
