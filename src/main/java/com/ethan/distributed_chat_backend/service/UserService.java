package com.ethan.distributed_chat_backend.service;

import com.ethan.distributed_chat_backend.dto.LoginRequest;
import com.ethan.distributed_chat_backend.dto.RegisterRequest;
import com.ethan.distributed_chat_backend.model.User;
import com.ethan.distributed_chat_backend.repository.UserRepository;
import com.ethan.distributed_chat_backend.security.JwtService;
import org.springframework.stereotype.Service;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.ethan.distributed_chat_backend.dto.LoginResponse;
import com.ethan.distributed_chat_backend.security.JwtService;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final AuthenticationManager authenticationManager;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public UserService(UserRepository userRepository,
                       AuthenticationManager authenticationManager,
                       PasswordEncoder passwordEncoder, JwtService jwtService) {

        this.userRepository = userRepository;
        this.authenticationManager = authenticationManager;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public User register(RegisterRequest request) {

        if (request.getUsername() == null || request.getUsername().isBlank()) {
            return null;
        }

        if (request.getPassword() == null || request.getPassword().isBlank()) {
            return null;
        }

        User existingUser = userRepository.findByUsername(request.getUsername());

        if (existingUser != null) {
            return null;
        }

        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        return userRepository.save(user);
    }

    public LoginResponse login(LoginRequest request) {

        try {

            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            request.getUsername(),
                            request.getPassword()
                    )
            );

            String token = jwtService.generateToken(request.getUsername());

            return new LoginResponse(token);

        } catch (AuthenticationException e) {

            return null;

        }
    }
}
