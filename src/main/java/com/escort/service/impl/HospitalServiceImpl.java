package com.escort.service.impl;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.escort.entity.Hospital;
import com.escort.mapper.HospitalMapper;
import com.escort.service.HospitalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HospitalServiceImpl implements HospitalService {

    @Autowired
    private HospitalMapper hospitalMapper;

    @Override
    public List<Hospital> searchHospitals(String keyword) {
        return hospitalMapper.selectList(Wrappers.<Hospital>lambdaQuery()
                .like(Hospital::getName, keyword)
                .eq(Hospital::getStatus, 1));
    }

    @Override
    public List<Hospital> listEnabledHospitals() {
        return hospitalMapper.selectList(Wrappers.<Hospital>lambdaQuery()
                .eq(Hospital::getStatus, 1));
    }

    @Override
    public Hospital getById(Long id) {
        return hospitalMapper.selectById(id);
    }
}
