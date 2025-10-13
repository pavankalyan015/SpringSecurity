package com.learningspringsecurity.SpringSecurity.controller;


import com.learningspringsecurity.SpringSecurity.entity.UserInfo;
import com.learningspringsecurity.SpringSecurity.service.UserInfoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    private final UserInfoService service;

    public UserController(UserInfoService service) {
        this.service = service;
    }

    @GetMapping("/profile")
    public String profile() {
        return "USER PROFILE: Accessible by USER and ADMIN";
    }

    @GetMapping("/all")
    public List<UserInfo> getAllUsers() {
        return service.getAllUsers(); // ADMIN can see all users
    }
}