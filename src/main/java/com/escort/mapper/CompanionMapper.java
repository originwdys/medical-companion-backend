package com.escort.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.escort.entity.Companion;

public interface CompanionMapper extends BaseMapper<Companion> {
    int updateByPrimaryKeySelective(Companion record);
}