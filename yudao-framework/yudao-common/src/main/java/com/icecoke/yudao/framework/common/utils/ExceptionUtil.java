package com.icecoke.yudao.framework.common.utils;


import cn.hutool.core.util.StrUtil;

public class ExceptionUtil {
    public static String doFormat(String message, Object... params) {
        return StrUtil.format(message, params);
    }
}
