package com.shop.pojo;

public class Result<T> {
    private Integer code;
    private String message;
    private Object data;

    public Result() {
    }

    public Result(Integer code, String message) {
        this.code = code;
        this.message = message;
    }

    public Result(Integer code, String message, Object data) {
        this.code = code;
        this.message = message;
        this.data = data;
    }
    //成功
    public static <T>Result<T> success(T data){
        return new Result<>(200,"操作成功",data);
    }
    //成功
    public static <T>Result<T> success(){
        return new Result<>(200,"操作成功",null);
    }

    //失败
    public static <T>Result<T> error(String message){
        return new Result<>(400,message,null);
    }
    //失败
    public static <T>Result<T> error(Integer code, String message){
        return new Result<>(code,message,null);
    }

    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Object getData() {
        return data;
    }

    public void setData(Object data) {
        this.data = data;
    }
}

