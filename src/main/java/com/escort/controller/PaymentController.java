package com.escort.controller;

import com.escort.common.Result;
import com.escort.dto.PaymentCreateReq;
import com.escort.dto.PaymentNotifyReq;
import com.escort.service.PaymentService;
import com.escort.utils.UserContextUtil;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @PostMapping("/create")
    public Result<Map<String, Object>> create(@Valid @RequestBody PaymentCreateReq req) {
        Long userId = UserContextUtil.getCurrentUserId();
        return Result.success(paymentService.createPayment(userId, req.getOrderId()));
    }

    @PostMapping("/notify")
    public Result<?> notify(@Valid @RequestBody PaymentNotifyReq req) {
        paymentService.handleNotify(req.getOrderNo(), req.getPayNo(), req.getRawData());
        return Result.success(null);
    }
}
