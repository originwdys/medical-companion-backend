package com.escort.service;

public interface WxService {
    /**
     * 根据 code 获取微信 openid
     */
    String getOpenid(String code);
}
