package com.escort.service.impl;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.escort.dto.OrderCreateReq;
import com.escort.entity.OrderMain;
import com.escort.enums.OrderStatusEnum;
import com.escort.enums.ResultCodeEnum;
import com.escort.exception.BizException;
import com.escort.mapper.OrderMainMapper;
import com.escort.service.OrderService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderMainMapper orderMainMapper;

    @Override
    @Transactional
    public OrderMain createOrder(OrderCreateReq orderCreateReq, Long userId) {
        // 将DTO转换为Entity
        OrderMain order = new OrderMain();
        BeanUtils.copyProperties(orderCreateReq, order);

        // 设置系统自动生成的字段
        order.setUserId(userId);
        String orderNo = "ORD" + System.currentTimeMillis() + UUID.randomUUID().toString().substring(0, 4).toUpperCase();
        order.setOrderNo(orderNo);
        order.setStatus(OrderStatusEnum.WAIT_PAY.getCode());
        order.setPayStatus(0);
        order.setIsDeleted(0);

        orderMainMapper.insert(order);
        return order;
    }

    @Override
    @Transactional
    public boolean paySuccess(String orderNo) {
        OrderMain order = orderMainMapper.selectOne(Wrappers.<OrderMain>lambdaQuery()
                .eq(OrderMain::getOrderNo, orderNo));
        if (order != null && order.getStatus().equals(OrderStatusEnum.WAIT_PAY.getCode())) {
            order.setStatus(OrderStatusEnum.PAID.getCode());
            order.setPayStatus(1);
            return orderMainMapper.updateById(order) > 0;
        }
        return false;
    }

    @Override
    @Transactional
    public boolean cancelOrder(Long orderId, Long userId) {
        OrderMain order = getOrderById(orderId, userId);
        if (order != null && order.getStatus().equals(OrderStatusEnum.WAIT_PAY.getCode())) {
            order.setStatus(OrderStatusEnum.CLOSED.getCode());
            return orderMainMapper.updateById(order) > 0;
        }
        return false;
    }

    @Override
    public List<OrderMain> listByUserId(Long userId, Integer status) {
        return orderMainMapper.selectList(Wrappers.<OrderMain>lambdaQuery()
                .eq(OrderMain::getUserId, userId)
                .eq(status != null, OrderMain::getStatus, status)
                .orderByDesc(OrderMain::getCreatedAt));
    }

    @Override
    public OrderMain getOrderById(Long orderId, Long userId) {
        OrderMain order = orderMainMapper.selectById(orderId);
        if (order == null || !order.getUserId().equals(userId)) {
            throw new BizException(ResultCodeEnum.NOT_FOUND, "订单不存在或无权访问");
        }
        return order;
    }
}
