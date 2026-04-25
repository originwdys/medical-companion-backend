package com.escort.mapper;

import com.escort.entity.User;

public interface UserMapper {
    int updateByPrimaryKeySelective(User record);
}