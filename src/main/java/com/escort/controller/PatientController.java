package com.escort.controller;

import com.escort.common.Result;
import com.escort.entity.Patient;
import com.escort.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/patients")
public class PatientController {

    @Autowired
    private PatientService patientService;

    @GetMapping("/list")
    public Result<List<Patient>> list() {
        Long userId = (Long) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return Result.success(patientService.listByUserId(userId));
    }

    @PostMapping("/save")
    public Result<?> save(@RequestBody Patient patient) {
        Long userId = (Long) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        patient.setUserId(userId);
        patientService.saveOrUpdatePatient(patient);
        return Result.success(null);
    }

    @DeleteMapping("/{id}")
    public Result<?> delete(@PathVariable Long id) {
        Long userId = (Long) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        patientService.deleteById(id, userId);
        return Result.success(null);
    }
}
