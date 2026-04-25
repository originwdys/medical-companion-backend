package com.escort.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum OrderStatusEnum {

    WAIT_PAY(0, "待支付"),
    PAID(1, "已支付"),
    IN_SERVICE(2, "服务中"),
    FINISHED(3, "已完成"),
    CLOSED(4, "已关闭"),
    REFUND(5, "退款");

    private final int code;
    private final String desc;
}