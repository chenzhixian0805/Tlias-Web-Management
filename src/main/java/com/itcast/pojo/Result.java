    package com.itcast.pojo;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

    /**
 * 后端（Tomcat）给前端（浏览器）返回的统一结果
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Result {
    private Integer code;//响应编码,1表示成功，0表示7失败
    private String msg;//错误信息
    private Object data;//后端给前端返回数据

    //当请求成功后调用此方法给前端返回结果（不需要返回数据时调用）
    public static Result success() {
        Result result = new Result();
        result.code = 1;
        result.msg = "success";
        return result;
    }

    //当请求成功后调用此方法给前端返回结果（需要返回数据时调用）
    public static Result success(Object object) {
        Result result = new Result();
        result.data = object;
        result.code = 1;
        result.msg = "success";
        return result;
    }

    //当请求失败后调用此方法给前端返回对应的错误结果
    public static Result error(String msg) {
        Result result = new Result();
        result.msg = msg;
        result.code = 0;
        result.msg = "success";
        return result;
    }

}
