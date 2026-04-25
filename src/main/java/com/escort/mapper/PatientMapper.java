package com.escort.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.escort.entity.Patient;

public interface PatientMapper extends BaseMapper<Patient> {
    int updateByPrimaryKeySelective(Patient record);
}