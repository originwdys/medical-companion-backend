package com.escort.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.escort.entity.Rating;

public interface RatingMapper extends BaseMapper<Rating> {
    int updateByPrimaryKeySelective(Rating record);
}