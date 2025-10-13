package com.learningspringsecurity.SpringSecurity.service;

import com.learningspringsecurity.SpringSecurity.entity.UserInfo;
import com.learningspringsecurity.SpringSecurity.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserInfoService {

    private final UserRepository repo;

    public UserInfoService(UserRepository repo) {
        this.repo = repo;
    }

    public List<UserInfo> getAllUsers() {
        return repo.findAll();
    }

    public UserInfo getUserByUsername(String username) {
        return repo.findByUsername(username).orElse(null);
    }
}