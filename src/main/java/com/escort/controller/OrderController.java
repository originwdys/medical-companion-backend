package com.escort.controller;

import com.escort.common.Result;
import com.escort.dto.OrderCreateReq;
import com.escort.entity.OrderMain;
import com.escort.service.OrderService;
import com.escort.utils.UserContextUtil;
import com.escort.utils.VoConvertUtil;
import com.escort.vo.OrderVO;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
@Validated
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping("/create")
    public Result<OrderVO> create(@Valid @RequestBody OrderCreateReq orderCreateReq) {
        Long userId = UserContextUtil.getCurrentUserId();
        OrderMain order = orderService.createOrder(orderCreateReq, userId);
        return Result.success(VoConvertUtil.convertToOrderVO(order));
    }

    @GetMapping("/list")
    public Result<List<OrderVO>> list(@RequestParam(required = false) Integer status) {
        Long userId = UserContextUtil.getCurrentUserId();
        List<OrderMain> orders = orderService.listByUserId(userId, status);
        return Result.success(VoConvertUtil.convertToOrderVOList(orders));
    }

    @PostMapping("/{id}/cancel")
    public Result<?> cancel(@PathVariable Long id) {
        Long userId = UserContextUtil.getCurrentUserId();
        if (orderService.cancelOrder(id, userId)) {
            return Result.success(null);
        }
        return Result.fail("订单取消失败");
    }

    @GetMapping("/{id}")
    public Result<OrderVO> getById(@PathVariable Long id) {
        Long userId = UserContextUtil.getCurrentUserId();
        OrderMain order = orderService.getOrderById(id, userId);
        return Result.success(VoConvertUtil.convertToOrderVO(order));
    }
}
