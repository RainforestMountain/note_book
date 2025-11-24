package com.hongshu.gateway.service;

import java.io.IOException;

import com.hongshu.common.core.exception.CaptchaException;
import com.hongshu.common.core.web.domain.AjaxResult;

/**
 * 验证码处理
 *
 * @author hongshu
 */
public interface ValidateCodeService {
    /**
     * 生成验证码
     */
    public AjaxResult createCaptcha() throws IOException, CaptchaException;

    /**
     * 校验验证码
     */
    public void checkCaptcha(String key, String value) throws CaptchaException;
}
