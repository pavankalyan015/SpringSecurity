package com.learningspringsecurity.SpringSecurity.controller;

import com.learningspringsecurity.SpringSecurity.entity.UserInfo;
import com.learningspringsecurity.SpringSecurity.service.UserInfoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminController {

    private final UserInfoService service;

    public AdminController(UserInfoService service) {
        this.service = service;
    }

    @GetMapping("/profile")
    public String dashboard() {
        return "ADMIN DASHBOARD: Accessible by ADMIN only";
    }

    @GetMapping("/all")
    public List<UserInfo> manageUsers() {
        return service.getAllUsers();
    }
}
