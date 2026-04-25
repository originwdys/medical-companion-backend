package com.escort.service;

import com.escort.dto.PatientSaveReq;
import com.escort.entity.Patient;

import java.util.List;

public interface PatientService {
    /**
     * 获取用户的就诊人列表
     */
    List<Patient> listByUserId(Long userId);

    /**
     * 保存或更新就诊人（处理默认就诊人逻辑）
     */
    boolean saveOrUpdatePatient(PatientSaveReq req, Long userId);

    /**
     * 根据ID获取就诊人
     */
    Patient getById(Long id);

    /**
     * 删除就诊人（包含权限校验）
     */
    void deleteById(Long id, Long userId);
}
