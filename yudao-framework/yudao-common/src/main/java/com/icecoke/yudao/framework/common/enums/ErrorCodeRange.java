package com.icecoke.yudao.framework.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 服务错误码模块枚举
 * 定义各模块的错误码区间，格式参考：1-XXX-XXX-XXX
 */
@Getter
@AllArgsConstructor
public enum ErrorCodeRange {
    /**
     * 成功
     * 区间: [0 ~ 0]
     */
    SUCCESS("success", 0L, 0L),

    /**
     * 成功
     * 区间: [400 ~ 999]
     */
    GLOBAL("global", 400L, 999L);

    /**
     * 模块标识
     */
    private final String moduleCode;

    /**
     * 起始错误码 (包含)
     */
    private final long startCode;

    /**
     * 结束错误码 (不包含)
     */
    private final long endCode;

    /**
     * 判断给定的错误码是否属于当前模块区间
     *
     * @param code 错误码
     * @return true if in range
     */
    public boolean isInRange(long code) {
        return code >= startCode && code < endCode;
    }
}