package com.escort.mapper;

import com.escort.entity.Hospital;

public interface HospitalMapper {
    int updateByPrimaryKeySelective(Hospital record);
}