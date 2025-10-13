package com.learningspringsecurity.SpringSecurity.controller;

import com.learningspringsecurity.SpringSecurity.dto.AuthRequest;
import com.learningspringsecurity.SpringSecurity.service.AuthService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService service;

    public AuthController(AuthService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public String register(@RequestBody AuthRequest request) {
        return service.register(request.getUsername(), request.getPassword(), request.getRole());
    }

    @PostMapping("/login")
    public String login(@RequestBody AuthRequest request) {
        return service.login(request.getUsername(), request.getPassword());
    }
}
