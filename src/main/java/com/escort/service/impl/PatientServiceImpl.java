package com.escort.service.impl;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.escort.entity.Patient;
import com.escort.mapper.PatientMapper;
import com.escort.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PatientServiceImpl implements PatientService {

    @Autowired
    private PatientMapper patientMapper;

    @Override
    public List<Patient> listByUserId(Long userId) {
        return patientMapper.selectList(Wrappers.<Patient>lambdaQuery()
                .eq(Patient::getUserId, userId)
                .orderByDesc(Patient::getIsDefault)
                .orderByDesc(Patient::getCreatedAt));
    }

    @Override
    public Patient getById(Long id) {
        return patientMapper.selectById(id);
    }

    @Override
    public void deleteById(Long id, Long userId) {
        Patient patient = patientMapper.selectById(id);
        if (patient == null || !patient.getUserId().equals(userId)) {
            throw new RuntimeException("无权删除该就诊人");
        }
        patientMapper.deleteById(id);
    }

    @Override
    @Transactional
    public boolean saveOrUpdatePatient(Patient patient) {
        // 如果设置为默认就诊人，先取消该用户其他默认就诊人
        if (patient.getIsDefault() != null && patient.getIsDefault() == 1) {
            patientMapper.update(null, Wrappers.<Patient>lambdaUpdate()
                    .eq(Patient::getUserId, patient.getUserId())
                    .set(Patient::getIsDefault, 0));
        }

        if (patient.getId() == null) {
            return patientMapper.insert(patient) > 0;
        } else {
            return patientMapper.updateById(patient) > 0;
        }
    }
}
