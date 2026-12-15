package com.example.java.main.model.parpm;

public class LoginPo{
    private String password_hash;
    private int status;

    public void setPasswordHash(String pasword_hash){
        this.password_hash=password_hash;
    }

    public String getPasswordHash(){
        return password_hash;
    }

    public void srtStatus(int status){
        this.status=status;
    }

    public int getStatus(){
        return status;
    }
}