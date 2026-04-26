package com.escort.controller;

import com.escort.common.Result;
import com.escort.dto.RatingCreateReq;
import com.escort.entity.Rating;
import com.escort.service.RatingService;
import com.escort.utils.UserContextUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/ratings")
@Tag(name = "评价")
public class RatingController {

    @Autowired
    private RatingService ratingService;

    @PostMapping("/submit")
    @Operation(summary = "提交评价", description = "对已完成订单提交评价（同订单仅允许一次）")
    public Result<Rating> submit(@Valid @RequestBody RatingCreateReq req) {
        Long userId = UserContextUtil.getCurrentUserId();
        return Result.success(ratingService.createRating(userId, req.getOrderId(), req.getScore(), req.getContent(), req.getTags()));
    }

    @GetMapping("/order/{orderId}")
    @Operation(summary = "查询订单评价", description = "按订单ID查询评价（校验订单归属）")
    public Result<Rating> getByOrderId(@Parameter(description = "订单ID", required = true) @PathVariable Long orderId) {
        Long userId = UserContextUtil.getCurrentUserId();
        return Result.success(ratingService.getByOrderId(userId, orderId));
    }
}
