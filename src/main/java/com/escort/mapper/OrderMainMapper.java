package com.escort.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.escort.entity.OrderMain;

public interface OrderMainMapper extends BaseMapper<OrderMain> {
    int updateByPrimaryKeySelective(OrderMain record);
}