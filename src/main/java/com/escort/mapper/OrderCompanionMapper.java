package com.escort.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.escort.entity.OrderCompanion;

public interface OrderCompanionMapper extends BaseMapper<OrderCompanion> {
    int updateByPrimaryKeySelective(OrderCompanion record);
}