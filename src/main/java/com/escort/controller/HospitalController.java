package com.escort.controller;

import com.escort.common.Result;
import com.escort.entity.Hospital;
import com.escort.service.HospitalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/hospitals")
public class HospitalController {

    @Autowired
    private HospitalService hospitalService;

    @GetMapping("/list")
    public Result<List<Hospital>> list() {
        return Result.success(hospitalService.listEnabledHospitals());
    }

    @GetMapping("/search")
    public Result<List<Hospital>> search(@RequestParam String keyword) {
        return Result.success(hospitalService.searchHospitals(keyword));
    }

    @GetMapping("/{id}")
    public Result<Hospital> getById(@PathVariable Long id) {
        return Result.success(hospitalService.getById(id));
    }
}
