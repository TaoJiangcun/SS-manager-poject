package com.example.java.main.service;

import com.example.java.main.common.Result;
import com.example.java.main.model.dto.LoginDto;

public interface UserService{

    public Result<String> login(LoginDto dto);
}