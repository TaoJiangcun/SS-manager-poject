package com.example.java.main.common;
//让这一部分只负责包装返回结果

@Data
public static class Result {
    private String code;
    private String msg;
    private String data;

    
    public static String success(){
        Result<String> result = new Result<>();
        result.setCode(ResponseException.SUCCESS.getCode());
        result.setMsg(ResponseException.SUCCESS.getMsg());
        result.setData(ResonseException.SUCCESS.getData());
        return result;
    }

    public static String error(ResponseException res){
        Result<String> result = new Result<>();
        result.setCode(res.ERROR.getCode());
        result.setMsg(res.ERROR.getMsg());
        result.setData(res.ERROR.getData());
        return result;
    }

    
}
