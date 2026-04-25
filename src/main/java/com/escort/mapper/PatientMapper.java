package com.escort.mapper;

import com.escort.entity.Patient;

public interface PatientMapper {
    int updateByPrimaryKeySelective(Patient record);
}