package org.example.apitestknife.demo.vo;

import lombok.Data;

@Data
public class Result<T> {
    private int code;

    private String msg;

    private T data;

    // 成功的静态工厂方法
    public static <T> Result<T> success(T data) {
        return new Result<>(200, "success", data);
    }

    public static <T> Result<T> success(String msg, T data) {
        return new Result<>(200, msg, data);
    }

    // 失败的静态工厂方法
    public static <T> Result<T> fail(String msg) {
        return new Result<>(9100, msg, null);
    }

    public static <T> Result<T> fail(int code, String msg) {
        return new Result<>(code, msg, null);
    }

    // 构造方法
    protected Result() {
    }

    protected Result(int code, String msg, T data) {
        this.code = code;
        this.msg = msg;
        this.data = data;
    }
}

