package com.example.java.main.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import com.example.java.main.service.UserService;
import com.example.java.main.model.dto.LoginDto;
import com.example.java.main.common.Result;
import org.springframework.web.bind.annotation.PostMapping;


@RestController
@RequestMapping("/user")
public class UserController{

    private UserService userservice;

    @PostMapping("/login")
    public Result<String> login(LoginDto dto){
        return userservice.login(dto);
    }
}


