package com.learningspringsecurity.SpringSecurity.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import  com.learningspringsecurity.SpringSecurity.entity.UserInfo;

import java.util.Optional;

public interface UserRepository extends JpaRepository<UserInfo,Long> {
    Optional<UserInfo> findByUsername(String username);

}

