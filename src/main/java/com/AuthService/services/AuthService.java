package com.AuthService.services;


import com.AuthService.dto.RegisterRequest;

public interface AuthService {
    String register(RegisterRequest request);
}
