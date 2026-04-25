package com.escort.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.escort.entity.User;

public interface UserMapper extends BaseMapper<User> {
    int updateByPrimaryKeySelective(User record);
}