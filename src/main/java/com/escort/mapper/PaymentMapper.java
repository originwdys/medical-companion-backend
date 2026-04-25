package com.escort.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.escort.entity.Payment;

public interface PaymentMapper extends BaseMapper<Payment> {
    int updateByPrimaryKeySelective(Payment record);
}