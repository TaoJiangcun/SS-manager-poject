package com.example.java.main.service;

import com.example.java.main.model.entity.AccountPo;
import com.example.java.main.mapper.AccountMapper;
import com.example.java.main.common.Result;
import com.example.java.main.model.dto.LoginDto;
import java.time.Instant;

public class UserService{

    private AccountMapper accountmapper;
    private UserService userservice;

    public Result login(LoginDto dto){
        String password_hash = userservice.hashPassword(dto.getPassword());
        AccountPo accountpo = new AccountPo();
        accountpo.setId(dto.getId());
        accountpo.setPassword(password_hash);
        accountpo.setStatus(1);
        accountpo.setCreateAt(Instant.now());
    }
}