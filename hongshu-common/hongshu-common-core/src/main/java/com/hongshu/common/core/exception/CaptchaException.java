package com.hongshu.common.core.exception;

/**
 * 验证码错误异常类
 *
 * @author hongshu
 */
public class CaptchaException extends RuntimeException
{
    private static final long serialVersionUID = 1L;

    public CaptchaException(String msg)
    {
        super(msg);
    }
}
