package com.escort.controller;

import com.escort.common.Result;
import com.escort.dto.PaymentCreateReq;
import com.escort.dto.PaymentNotifyReq;
import com.escort.service.PaymentService;
import com.escort.utils.UserContextUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/payments")
@Tag(name = "支付")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @PostMapping("/create")
    @Operation(summary = "创建支付单", description = "根据订单生成支付记录并返回调起支付参数（当前为 mock 参数）")
    public Result<Map<String, Object>> create(@Valid @RequestBody PaymentCreateReq req) {
        Long userId = UserContextUtil.getCurrentUserId();
        return Result.success(paymentService.createPayment(userId, req.getOrderId()));
    }

    @PostMapping("/notify")
    @Operation(summary = "支付回调", description = "支付回调处理（幂等），更新支付记录与订单状态", security = {})
    public Result<?> notify(@Valid @RequestBody PaymentNotifyReq req) {
        paymentService.handleNotify(req.getOrderNo(), req.getPayNo(), req.getRawData());
        return Result.success(null);
    }
}
