package com.escort.mapper;

import com.escort.entity.OrderLog;

public interface OrderLogMapper {
    int updateByPrimaryKeySelective(OrderLog record);
}