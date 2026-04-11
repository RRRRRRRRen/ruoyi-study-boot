package com.icecoke.yudao.framework.common.pojo;

import lombok.Value;

@Value
public class ErrorCode {
    /**
     * error code
     */
    Integer code;
    /**
     * error message
     */
    String msg;
}
