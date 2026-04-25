package com.escort.mapper;

import com.escort.entity.Payment;

public interface PaymentMapper {
    int updateByPrimaryKeySelective(Payment record);
}