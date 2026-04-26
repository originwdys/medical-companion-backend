package com.escort.controller;

import com.escort.common.Result;
import com.escort.dto.OrderCreateReq;
import com.escort.entity.OrderMain;
import com.escort.service.OrderService;
import com.escort.utils.UserContextUtil;
import com.escort.utils.VoConvertUtil;
import com.escort.vo.OrderVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
@Validated
@Tag(name = "订单")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping("/create")
    @Operation(summary = "创建订单", description = "创建陪诊服务订单，默认状态为待支付")
    public Result<OrderVO> create(@Valid @RequestBody OrderCreateReq req) {
        Long userId = UserContextUtil.getCurrentUserId();
        OrderMain order = orderService.createOrder(req, userId);
        return Result.success(VoConvertUtil.convertToOrderVO(order));
    }

    @GetMapping("/list")
    @Operation(summary = "订单列表", description = "获取当前用户订单列表，支持按状态筛选")
    public Result<List<OrderVO>> list(@Parameter(description = "订单状态码，可选") @RequestParam(required = false) Integer status) {
        Long userId = UserContextUtil.getCurrentUserId();
        List<OrderMain> orders = orderService.listByUserId(userId, status);
        return Result.success(VoConvertUtil.convertToOrderVOList(orders));
    }

    @PostMapping("/{id}/cancel")
    @Operation(summary = "取消订单", description = "仅允许取消待支付订单")
    public Result<?> cancel(@Parameter(description = "订单ID", required = true) @PathVariable Long id) {
        Long userId = UserContextUtil.getCurrentUserId();
        if (orderService.cancelOrder(id, userId)) {
            return Result.success(null);
        }
        return Result.fail("订单取消失败");
    }

    @GetMapping("/{id}")
    @Operation(summary = "订单详情", description = "获取订单详情（校验订单归属）")
    public Result<OrderVO> getById(@Parameter(description = "订单ID", required = true) @PathVariable Long id) {
        Long userId = UserContextUtil.getCurrentUserId();
        OrderMain order = orderService.getOrderById(id, userId);
        return Result.success(VoConvertUtil.convertToOrderVO(order));
    }
}
