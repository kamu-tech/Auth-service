package com.AuthService.services;

import com.AuthService.dto.LoginRequest;
import com.AuthService.dto.LoginResponse;
import com.AuthService.dto.RegisterRequest;
import com.AuthService.entity.User;
import com.AuthService.repository.UserRepository;
import com.AuthService.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.security.autoconfigure.SecurityProperties;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService{
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    @Override
    public String register(RegisterRequest request) {
        if(userRepository.existsByEmail(request.getEmail()) || userRepository.existsByUsername(request.getUsername())){
            throw new RuntimeException("Username or email already exists");
        }
        User user=User.builder()
                .username(request.getUsername())
                .email(request.getEmail())
                .role(request.getRole())
                .password(passwordEncoder.encode(request.getPassword()))
                .build();
        userRepository.save(user);
        return "User Registered Successfully...";
    }

    @Override
    public LoginResponse login(LoginRequest request) {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.getUsernameOrEmail(),request.getPassword()));

        User user= userRepository.findByUsernameOrEmail(request.getUsernameOrEmail(),request.getUsernameOrEmail())
                .orElseThrow(()-> new UsernameNotFoundException("User not found"));

        String token= jwtService.generateToken((UserDetails) user);
        LoginResponse response=new LoginResponse();
        response.setToken(token);
        return response;
    }

}
