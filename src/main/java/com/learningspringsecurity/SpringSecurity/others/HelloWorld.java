package com.learningspringsecurity.SpringSecurity.others;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloWorld {

    @GetMapping(path="/hello")
    public String hello(HttpServletRequest req){
        return "Hello world - "+req.getSession().getId();
    }
    @GetMapping(path="/csrf")
    public CsrfToken csrfToken(HttpServletRequest req){
        return (CsrfToken) req.getAttribute("_csrf");
    }

}
