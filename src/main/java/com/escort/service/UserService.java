package com.escort.service;

import com.escort.entity.User;

public interface UserService {
    /**
     * 根据 openid 获取或创建用户
     */
    User getOrCreateByOpenid(String openid);
}
