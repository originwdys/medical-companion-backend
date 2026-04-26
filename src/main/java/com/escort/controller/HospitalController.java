package com.escort.controller;

import com.escort.common.Result;
import com.escort.entity.Hospital;
import com.escort.service.HospitalService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/hospitals")
@Tag(name = "医院")
public class HospitalController {

    @Autowired
    private HospitalService hospitalService;

    @GetMapping("/list")
    @Operation(summary = "医院列表", description = "获取可用医院列表", security = {})
    public Result<List<Hospital>> list() {
        return Result.success(hospitalService.listEnabledHospitals());
    }

    @GetMapping("/search")
    @Operation(summary = "搜索医院", description = "按关键字搜索可用医院", security = {})
    public Result<List<Hospital>> search(@Parameter(description = "搜索关键字", required = true) @RequestParam String keyword) {
        return Result.success(hospitalService.searchHospitals(keyword));
    }

    @GetMapping("/{id}")
    @Operation(summary = "医院详情", description = "根据ID获取医院详情", security = {})
    public Result<Hospital> getById(@Parameter(description = "医院ID", required = true) @PathVariable Long id) {
        return Result.success(hospitalService.getById(id));
    }
}
