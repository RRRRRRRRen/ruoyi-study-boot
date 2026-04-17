package com.icecoke.yudao.framework.common.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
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
