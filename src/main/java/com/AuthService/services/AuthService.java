package com.AuthService.services;


import com.AuthService.dto.LoginRequest;
import com.AuthService.dto.LoginResponse;
import com.AuthService.dto.RegisterRequest;

public interface AuthService {
    String register(RegisterRequest request);
    LoginResponse login(LoginRequest request);
}
