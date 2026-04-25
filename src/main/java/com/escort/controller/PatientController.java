package com.escort.controller;

import com.escort.common.Result;
import com.escort.entity.Patient;
import com.escort.service.PatientService;
import com.escort.utils.UserContextUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/patients")
public class PatientController {

    @Autowired
    private PatientService patientService;

    @GetMapping("/list")
    public Result<List<Patient>> list() {
        Long userId = UserContextUtil.getCurrentUserId();
        return Result.success(patientService.listByUserId(userId));
    }

    @PostMapping("/save")
    public Result<?> save(@RequestBody Patient patient) {
        Long userId = UserContextUtil.getCurrentUserId();
        patient.setUserId(userId);
        patientService.saveOrUpdatePatient(patient);
        return Result.success(null);
    }

    @DeleteMapping("/{id}")
    public Result<?> delete(@PathVariable Long id) {
        Long userId = UserContextUtil.getCurrentUserId();
        patientService.deleteById(id, userId);
        return Result.success(null);
    }
}
