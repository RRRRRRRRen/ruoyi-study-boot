package com.icecoke.yudao.framework.common.pojo;

import com.icecoke.yudao.framework.common.enums.GlobalErrorCode;
import lombok.Value;

import java.io.Serializable;
import java.util.Objects;

@Value
public class CommonResult<T> implements Serializable {
    /**
     * error code
     */
    Integer code;
    /**
     * error message
     */
    String msg;
    /**
     * return data
     */
    T data;

    public static <T> CommonResult<T> success(T data) {
        return new CommonResult<>(GlobalErrorCode.SUCCESS.getCode(), GlobalErrorCode.SUCCESS.getMsg(), data);
    }

    /**
     * return CommonResult from code and message
     */
    public static <T> CommonResult<T> error(Integer code, String message) {
        return new CommonResult<>(code, message, null);
    }

    /**
     * covert ErrorCode to CommonResult
     */
    public static <T> CommonResult<T> error(ErrorCode errorCode) {
        return error(errorCode.getCode(), errorCode.getMsg());
    }

    /**
     * format message params to CommonResult
     */
    public static <T> CommonResult<T> error(ErrorCode errorCode, Object... params) {
        Integer code = errorCode.getCode();
        String message = errorCode.getMsg();
        return error(errorCode.getCode(), errorCode.getMsg());
    }

    public static boolean isSuccess(Integer code) {
        return Objects.equals(code, GlobalErrorCode.SUCCESS.getCode());
    }

    public static boolean isSuccess(CommonResult result) {
        return Objects.equals(result.getCode(), GlobalErrorCode.SUCCESS.getCode());
    }
}
