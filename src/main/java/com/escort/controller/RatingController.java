package com.escort.controller;

import com.escort.common.Result;
import com.escort.dto.RatingCreateReq;
import com.escort.entity.Rating;
import com.escort.service.RatingService;
import com.escort.utils.UserContextUtil;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/ratings")
public class RatingController {

    @Autowired
    private RatingService ratingService;

    @PostMapping("/submit")
    public Result<Rating> submit(@Valid @RequestBody RatingCreateReq req) {
        Long userId = UserContextUtil.getCurrentUserId();
        return Result.success(ratingService.createRating(userId, req.getOrderId(), req.getScore(), req.getContent(), req.getTags()));
    }

    @GetMapping("/order/{orderId}")
    public Result<Rating> getByOrderId(@PathVariable Long orderId) {
        Long userId = UserContextUtil.getCurrentUserId();
        return Result.success(ratingService.getByOrderId(userId, orderId));
    }
}
