package com.example.java.main.common;
//让这一部分只负责包装返回结果

import lombok.Data;


@Data
public class Result<T> {
    private String code;
    private String msg;
    private String data;

    
    public  Result success(String data){
        Result<String> result = new Result<>();
        result.setCode(ResponseException.SUCCESS.getCode());
        result.setMsg(ResponseException.SUCCESS.getMsg());
        result.setData(data);
        return result;
    }

    public  Result error(ResponseException res,String data){
        Result<String> result = new Result<>();
        result.setCode(res.ERROR.getCode());
        result.setMsg(res.ERROR.getMsg());
        result.setData(data);
        return result;
    }

    
}
