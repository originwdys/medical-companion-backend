package com.escort.service;

import com.escort.entity.Hospital;

import java.util.List;

public interface HospitalService {
    /**
     * 根据名称搜索医院
     */
    List<Hospital> searchHospitals(String keyword);

    /**
     * 获取启用状态的医院列表
     */
    List<Hospital> listEnabledHospitals();

    /**
     * 根据ID获取医院详情
     */
    Hospital getById(Long id);
}
