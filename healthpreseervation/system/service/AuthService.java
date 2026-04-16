package com.example.healthpreseervation.system.service;

import com.example.healthpreseervation.system.dto.LoginRequest;
import com.example.healthpreseervation.system.dto.LoginResponse;

public interface AuthService {
    LoginResponse login(LoginRequest request);
    void sendForgetCode(String email);
    void resetPassword(String email, String code, String newPassword);
}
