package com.escort.service.impl;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.escort.dto.PatientSaveReq;
import com.escort.entity.Patient;
import com.escort.enums.ResultCodeEnum;
import com.escort.exception.BizException;
import com.escort.mapper.PatientMapper;
import com.escort.service.PatientService;
import org.springframework.beans.BeanUtils;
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
            throw new BizException(ResultCodeEnum.FORBIDDEN, "无权删除该就诊人");
        }
        patientMapper.deleteById(id);
    }

    @Override
    @Transactional
    public boolean saveOrUpdatePatient(PatientSaveReq req, Long userId) {
        // 将DTO转换为Entity
        Patient patient = new Patient();
        BeanUtils.copyProperties(req, patient);

        // 设置系统字段
        patient.setUserId(userId);

        // 如果设置为默认就诊人，先取消该用户其他默认就诊人
        if (patient.getIsDefault() != null && patient.getIsDefault() == 1) {
            patientMapper.update(null, Wrappers.<Patient>lambdaUpdate()
                    .eq(Patient::getUserId, userId)
                    .set(Patient::getIsDefault, 0));
        }

        if (patient.getId() == null) {
            return patientMapper.insert(patient) > 0;
        } else {
            // 更新时校验权限
            Patient existPatient = patientMapper.selectById(patient.getId());
            if (existPatient == null || !existPatient.getUserId().equals(userId)) {
                throw new BizException(ResultCodeEnum.FORBIDDEN, "无权修改该就诊人");
            }
            return patientMapper.updateById(patient) > 0;
        }
    }
}
