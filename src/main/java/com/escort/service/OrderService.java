package com.escort.service;

import com.escort.dto.OrderCreateReq;
import com.escort.entity.OrderMain;

import java.util.List;

public interface OrderService {
    /**
     * 创建订单
     */
    OrderMain createOrder(OrderCreateReq orderCreateReq, Long userId);

    /**
     * 支付订单成功回调
     */
    boolean paySuccess(String orderNo);

    /**
     * 取消订单（包含权限校验）
     */
    boolean cancelOrder(Long orderId, Long userId);

    /**
     * 获取用户的订单列表
     */
    List<OrderMain> listByUserId(Long userId, Integer status);

    /**
     * 根据ID获取订单详情（包含权限校验）
     */
    OrderMain getOrderById(Long orderId, Long userId);
}
