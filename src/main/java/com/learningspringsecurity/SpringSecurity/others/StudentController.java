package com.learningspringsecurity.SpringSecurity.others;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@RestController
public class StudentController {
    List<Student> Students = new ArrayList<>(Arrays.asList(new Student("Pavan","N190432",18),new Student("Kalyan","N190432",188)));

    @GetMapping("/stu")
    public  List<Student> stu(){
        return Students;
    }
    @PostMapping("/add")
    public void add(@RequestBody Student st){
        Students.add(st);
    }
    @GetMapping("/token")
    public CsrfToken token(HttpServletRequest req){
        return (CsrfToken) req.getAttribute("_csrf");
    }



}
