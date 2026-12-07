package com.example.java.main.model.entity;

import java.time.Instant;
public class AccountPo{

    private String id;
    private String passwordHash;
    private int status;
    private Instant createAt;

    public void setId(String id){
        this.id=id;
    }

    public String getId(){
        return id;
    }

    public void setPasswordHash(String passwordHash){
        this.id=passwordHash;
    }

    public String  getPasswordHash(){
        return passwordHash;
    }

    public void setStatus(int status){
        this.status=status;
    }

    public int getstatus(){
        return status;
    }

    public Instant getCreateAt(){
        return createAt;
    }

    public void setCreateAt(Instant createAt){
        this.createAt=createAt;
    }

    
}