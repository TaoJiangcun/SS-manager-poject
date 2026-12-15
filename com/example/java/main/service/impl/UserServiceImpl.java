package com.example.java.main.service.impl;

import java.time.Instant;

import com.example.java.main.common.ResponseException;
import com.example.java.main.model.entity.AccountPo;
import com.example.java.main.model.parpm.LoginPo;
import com.example.java.main.service.UserService;
import com.example.java.main.common.Result;
import com.example.java.main.model.dto.LoginDto;
import de.mkammerer.argon2.Argon2;
import de.mkammerer.argon2.Argon2Factory;
import com.example.java.main.mapper.AccountMapper;

public class UserserviceImpl{

    private UserService userservice;
    private AccountMapper accountmapper;
    Argon2 argon2 =  Argon2Factory.create(Argon2Factory.Argon2Types.ARGON2id);

    public Result login(LoginDto dto){
        
    }

    //以下为本类私有方法

    private String hashPassword(String password){
        String password_hash = argon2.hash(2, 19 * 1024, 1, newPassword.toCharArray());
        
        return password_hash;
    }
}