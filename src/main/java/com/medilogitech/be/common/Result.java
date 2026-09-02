package com.medilogitech.be.common;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter

public class Result<T> {

    private boolean success;
    private String err_msg;
    private Object err_cd;
    private T result;

    public Result(T t) {
        this.result = t;
    }

    public Result(boolean isSuccess) {
        this.success = isSuccess;
    }

    public Result(boolean isSuccess, T t) {
        this.result = t;
        this.success = isSuccess;
    }

    public static <T> Result<T> of(T t) {
        return new Result<T>(t);
    }

    public static <T> Result<T> of(boolean isSuccess, T t) {
        return new Result<T>(isSuccess, t);
    }

    public static <T> Result<T> of(boolean isSuccess){
        return new Result<T>(isSuccess);
    }
    
    
    public void setSuccess(boolean success) {
        this.success = success;
    }

    public void setErr_cd(String err_cd) {
        this.err_cd = err_cd;
    }

    public void setErr_msg(String err_msg) {
        this.err_msg = err_msg;
    }

}
