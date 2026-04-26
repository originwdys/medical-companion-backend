package com.escort.service.impl;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.escort.entity.OrderMain;
import com.escort.entity.Payment;
import com.escort.enums.OrderStatusEnum;
import com.escort.enums.ResultCodeEnum;
import com.escort.exception.BizException;
import com.escort.mapper.OrderMainMapper;
import com.escort.mapper.PaymentMapper;
import com.escort.service.PaymentService;
import com.escort.service.SubscribeMessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
public class PaymentServiceImpl implements PaymentService {

    @Autowired
    private PaymentMapper paymentMapper;
    @Autowired
    private OrderMainMapper orderMainMapper;
    @Autowired
    private SubscribeMessageService subscribeMessageService;

    @Override
    @Transactional
    public Map<String, Object> createPayment(Long userId, Long orderId) {
        OrderMain order = orderMainMapper.selectById(orderId);
        if (order == null) {
            throw new BizException(ResultCodeEnum.NOT_FOUND, "订单不存在");
        }
        if (!order.getUserId().equals(userId)) {
            throw new BizException(ResultCodeEnum.FORBIDDEN, "无权支付该订单");
        }
        if (order.getStatus() != OrderStatusEnum.WAIT_PAY.getCode()) {
            throw new BizException(ResultCodeEnum.BIZ_ERROR, "订单当前状态不可支付");
        }

        List<Payment> existing = paymentMapper.selectList(Wrappers.<Payment>lambdaQuery()
                .eq(Payment::getOrderId, orderId)
                .eq(Payment::getPayStatus, 0)
                .orderByDesc(Payment::getId));

        Payment payment;
        if (existing != null && !existing.isEmpty()) {
            payment = existing.get(0);
        } else {
            String payNo = "PAY" + System.currentTimeMillis() + UUID.randomUUID().toString().substring(0, 4).toUpperCase();
            payment = Payment.builder()
                    .orderId(order.getId())
                    .orderNo(order.getOrderNo())
                    .payNo(payNo)
                    .payChannel("WECHAT")
                    .payAmount(order.getTotalAmount())
                    .payStatus(0)
                    .build();
            paymentMapper.insert(payment);
        }

        Map<String, Object> payParams = new HashMap<>();
        payParams.put("orderNo", order.getOrderNo());
        payParams.put("payNo", payment.getPayNo());
        payParams.put("payAmount", payment.getPayAmount());
        payParams.put("nonceStr", UUID.randomUUID().toString().replace("-", ""));
        payParams.put("timeStamp", String.valueOf(System.currentTimeMillis() / 1000));
        payParams.put("package", "prepay_id=mock");
        payParams.put("signType", "RSA");
        payParams.put("paySign", "mock");
        return payParams;
    }

    @Override
    @Transactional
    public boolean handleNotify(String orderNo, String payNo, String rawData) {
        Payment payment = paymentMapper.selectOne(Wrappers.<Payment>lambdaQuery().eq(Payment::getPayNo, payNo));
        if (payment == null) {
            throw new BizException(ResultCodeEnum.NOT_FOUND, "支付流水不存在");
        }

        if (payment.getPayStatus() != null && payment.getPayStatus() == 1) {
            return true;
        }

        int updated = paymentMapper.update(null, Wrappers.<Payment>lambdaUpdate()
                .eq(Payment::getId, payment.getId())
                .eq(Payment::getPayStatus, 0)
                .set(Payment::getPayStatus, 1)
                .set(Payment::getNotifyData, rawData));

        if (updated == 0) {
            return true;
        }

        OrderMain order = orderMainMapper.selectOne(Wrappers.<OrderMain>lambdaQuery().eq(OrderMain::getOrderNo, orderNo));
        if (order == null) {
            throw new BizException(ResultCodeEnum.NOT_FOUND, "订单不存在");
        }

        if (order.getStatus() == OrderStatusEnum.PAID.getCode()) {
            return true;
        }

        order.setStatus(OrderStatusEnum.PAID.getCode());
        order.setPayStatus(1);
        int orderUpdated = orderMainMapper.updateById(order);
        if (orderUpdated == 0) {
            throw new BizException(ResultCodeEnum.BIZ_ERROR, "订单状态更新失败，请重试");
        }

        subscribeMessageService.sendPaySuccess(order.getUserId(), order.getOrderNo());
        return true;
    }
}
