package com.example.healthpreseervation.system.controller;

import com.example.healthpreseervation.common.Result;
import com.example.healthpreseervation.system.dto.LoginRequest;
import com.example.healthpreseervation.system.dto.LoginResponse;
import com.example.healthpreseervation.system.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/login")
    public Result<LoginResponse> login(@RequestBody LoginRequest request) {
        try {
            LoginResponse response = authService.login(request);
            return Result.success(response);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PostMapping("/logout")
    public Result<Void> logout() {
        return Result.success();
    }

    @PostMapping("/forget/send-code")
    public Result<Void> sendForgetCode(@RequestParam String email) {
        try {
            authService.sendForgetCode(email);
            return Result.success();
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PostMapping("/forget/reset")
    public Result<Void> resetPassword(@RequestParam String email,
                                      @RequestParam String code,
                                      @RequestParam String newPassword) {
        try {
            authService.resetPassword(email, code, newPassword);
            return Result.success();
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
}

