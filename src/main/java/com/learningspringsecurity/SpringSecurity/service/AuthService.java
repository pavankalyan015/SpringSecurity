package com.learningspringsecurity.SpringSecurity.service;

import com.learningspringsecurity.SpringSecurity.entity.Role;
import com.learningspringsecurity.SpringSecurity.entity.UserInfo;
import com.learningspringsecurity.SpringSecurity.repository.UserRepository;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;


@Service
public class AuthService {

    private final UserRepository repo;
    private final JwtService jwtService;
    private final BCryptPasswordEncoder encoder;
    private final AuthenticationManager authManager;

    public AuthService(UserRepository repo, JwtService jwtService,
                       BCryptPasswordEncoder encoder, AuthenticationManager authManager) {
        this.repo = repo;
        this.jwtService = jwtService;
        this.encoder = encoder;
        this.authManager = authManager;
    }

    public String register(String username, String password, String roleStr) {
        Role role = roleStr.equalsIgnoreCase("admin") ? Role.ADMIN : Role.USER;
        UserInfo user = new UserInfo();
        user.setUsername(username);
        user.setPassword(encoder.encode(password));
        user.setRole(role);
        repo.save(user);
        return "Registered as " + role.name();
    }

    public String login(String username, String password) {
        authManager.authenticate(new UsernamePasswordAuthenticationToken(username, password));

        UserInfo user = repo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return jwtService.generateToken(user.getUsername(), user.getRole().name());
    }
}

