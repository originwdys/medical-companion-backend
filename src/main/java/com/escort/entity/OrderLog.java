package com.escort.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 订单状态流转日志
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@TableName("order_log")
public class OrderLog {
    /**
     * 日志ID
     */
    private Long id;

    /**
     * 订单ID
     */
    private Long orderId;

    /**
     * 原状态
     */
    private Integer fromStatus;

    /**
     * 目标状态
     */
    private Integer toStatus;

    /**
     * 操作人
     */
    private String operator;

    /**
     * 备注
     */
    private String remark;

    /**
     * 创建时间
     */
    private LocalDateTime createdAt;
}