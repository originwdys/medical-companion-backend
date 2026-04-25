package com.escort.service.impl;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.escort.entity.User;
import com.escort.mapper.UserMapper;
import com.escort.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Override
    public User getOrCreateByOpenid(String openid) {
        User user = userMapper.selectOne(Wrappers.<User>lambdaQuery().eq(User::getOpenId, openid));
        if (user == null) {
            user = User.builder()
                    .openId(openid)
                    .status(1)
                    .build();
            userMapper.insert(user);
        }
        return user;
    }
}
