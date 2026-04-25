package com.escort.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.escort.entity.Hospital;

public interface HospitalMapper extends BaseMapper<Hospital> {
    int updateByPrimaryKeySelective(Hospital record);
}