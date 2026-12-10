package com.example.java.main.controller;

@RestController
@RequestMapping("/user")
public class UserController{

    private UserService userservice;

    @postMapping("/login")
    public Result login(LoginDto dto){
        return userservice.login(dto);
    }
}