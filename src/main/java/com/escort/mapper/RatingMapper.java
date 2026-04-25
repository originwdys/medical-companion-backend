package com.escort.mapper;

import com.escort.entity.Rating;

public interface RatingMapper {
    int updateByPrimaryKeySelective(Rating record);
}