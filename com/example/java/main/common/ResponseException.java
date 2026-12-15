package com.example.java.main.common;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsconstructor
public enum ResponseException {
    
   SUCCESS("000000","操作成功"),
   ERROR("111111","服务器内部错误"),

   //账号
   ERROR_ACCOUNTORPASSWORD("2000001","账号或密码错误");

   private String code;
   private String msg;
}
