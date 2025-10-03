package com.learningspringsecurity.SpringSecurity.controller;

import com.learningspringsecurity.SpringSecurity.entity.UserInfo;
import com.learningspringsecurity.SpringSecurity.service.UserInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
    @Autowired
    private UserInfoService userInfoService;

    @PostMapping(path="/register")
    public UserInfo register(@RequestBody UserInfo userInfo){
        return userInfoService.register(userInfo);

    }

    @PostMapping(path ="/login")
    public String login(@RequestBody UserInfo userInfo){
        return userInfoService.verify(userInfo);
    }

}
