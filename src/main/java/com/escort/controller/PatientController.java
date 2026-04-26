package com.escort.controller;

import com.escort.common.Result;
import com.escort.dto.PatientSaveReq;
import com.escort.entity.Patient;
import com.escort.service.PatientService;
import com.escort.utils.UserContextUtil;
import com.escort.utils.VoConvertUtil;
import com.escort.vo.PatientVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/patients")
@Validated
@Tag(name = "就诊人")
public class PatientController {

    @Autowired
    private PatientService patientService;

    @GetMapping("/list")
    @Operation(summary = "就诊人列表", description = "获取当前登录用户的就诊人列表（按默认/创建时间排序）")
    public Result<List<PatientVO>> list() {
        Long userId = UserContextUtil.getCurrentUserId();
        List<Patient> patients = patientService.listByUserId(userId);
        return Result.success(VoConvertUtil.convertToPatientVOList(patients));
    }

    @PostMapping("/save")
    @Operation(summary = "新增/更新就诊人", description = "保存就诊人信息，支持设置默认就诊人")
    public Result<?> save(@Valid @RequestBody PatientSaveReq req) {
        Long userId = UserContextUtil.getCurrentUserId();
        patientService.saveOrUpdatePatient(req, userId);
        return Result.success(null);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除就诊人", description = "仅允许删除归属当前用户的就诊人")
    public Result<?> delete(@Parameter(description = "就诊人ID", required = true) @PathVariable Long id) {
        Long userId = UserContextUtil.getCurrentUserId();
        patientService.deleteById(id, userId);
        return Result.success(null);
    }
}
