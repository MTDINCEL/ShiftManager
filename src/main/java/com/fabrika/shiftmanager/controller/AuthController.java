package com.fabrika.shiftmanager.controller;

import com.fabrika.shiftmanager.dto.LoginRequestDTO;
import com.fabrika.shiftmanager.dto.RegisterRequestDTO;
import com.fabrika.shiftmanager.service.AuthService;
import io.swagger.v3.oas.annotations.tags.Tag; // YENİ EKLENDİ
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
// YENİ EKLENDİ: Swagger'da bu bölümü "1 numara" olarak sıralayacak
@Tag(name = "1. Güvenlik ve Giriş (Auth)", description = "Kayıt olma ve giriş yapma işlemleri")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public String register(@RequestBody RegisterRequestDTO request) {
        return authService.registerAdmin(request);
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequestDTO request) {
        return authService.login(request);
    }
}