package com.example.java.main.common;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgscontructor
public enum ResponseException {
    
   SUCCESS("000000","操作成功"),
   ERROR("111111","服务器内部错误");

   private String code;
   private String msg;
}
