package com.escort.controller;

import com.escort.common.Result;
import com.escort.dto.PatientSaveReq;
import com.escort.entity.Patient;
import com.escort.service.PatientService;
import com.escort.utils.UserContextUtil;
import com.escort.utils.VoConvertUtil;
import com.escort.vo.PatientVO;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/patients")
@Validated
public class PatientController {

    @Autowired
    private PatientService patientService;

    @GetMapping("/list")
    public Result<List<PatientVO>> list() {
        Long userId = UserContextUtil.getCurrentUserId();
        List<Patient> patients = patientService.listByUserId(userId);
        return Result.success(VoConvertUtil.convertToPatientVOList(patients));
    }

    @PostMapping("/save")
    public Result<?> save(@Valid @RequestBody PatientSaveReq req) {
        Long userId = UserContextUtil.getCurrentUserId();
        patientService.saveOrUpdatePatient(req, userId);
        return Result.success(null);
    }

    @DeleteMapping("/{id}")
    public Result<?> delete(@PathVariable Long id) {
        Long userId = UserContextUtil.getCurrentUserId();
        patientService.deleteById(id, userId);
        return Result.success(null);
    }
}
