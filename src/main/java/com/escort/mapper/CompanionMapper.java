package com.escort.mapper;

import com.escort.entity.Companion;

public interface CompanionMapper {
    int updateByPrimaryKeySelective(Companion record);
}