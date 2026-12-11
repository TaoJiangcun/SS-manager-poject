package com.example.java.main.service.impl;

import com.example.java.main.common.ResponseException;
import com.example.java.main.model.entity.AccountPo;
import com.example.java.main.model.parpm.LoginPo;

public class UserserviceImple{

    private UserService userservice;

    public Result login(LoginDto dto){
        String password_hash = userservice.hashPassword(dto.getPassword());

        AccountPo accountpo = new AccountPo();
        accountpo.setId(dto.getId());
        accountpo.setPassword(password_hash);
        accountpo.setStatus(1);
        accountpo.setCreateAt(Instant.now());

        LoginPo loginpo = accountmapper.login(dto.getId());

        ResponseException error = ResponseException.ERRORACCOUNTORPASSWORD;

        if(loginpo == null){
            return Result.error(error);
        }

        if(loginpo.getStatus() == 0){
            accountmapper.setStatus(dto.getId());
        }
        if(loginpo.getStatus() == 1){
            if(dto.getPasswordHash()!= login.getPassword()){
                return Result.error(error);
            }
        }
        
        return Result.success(ResponseException.SUCCESS);
    }
}