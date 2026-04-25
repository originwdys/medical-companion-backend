package com.escort.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.escort.entity.OrderLog;

public interface OrderLogMapper extends BaseMapper<OrderLog> {
    int updateByPrimaryKeySelective(OrderLog record);
}