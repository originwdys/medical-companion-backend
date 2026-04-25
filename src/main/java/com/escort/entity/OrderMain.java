package com.escort.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 订单主表
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@TableName("order_main")
public class OrderMain {
    /**
     * 订单ID
     */
    private Long id;

    /**
     * 订单号（唯一）
     */
    private String orderNo;

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 就诊人ID
     */
    private Long patientId;

    /**
     * 医院ID
     */
    private Long hospitalId;

    /**
     * 服务类型（1陪诊 2代办等）
     */
    private Byte serviceType;

    /**
     * 订单状态（待支付/已支付/服务中/完成/关闭/退款）
     */
    private Byte status;

    /**
     * 支付状态：0未支付 1已支付
     */
    private Byte payStatus;

    /**
     * 订单总金额
     */
    private BigDecimal totalAmount;

    /**
     * 实际支付金额
     */
    private BigDecimal payAmount;

    /**
     * 预约时间
     */
    private Date appointmentTime;

    /**
     * 联系人
     */
    private String contactName;

    /**
     * 联系电话
     */
    private String contactPhone;

    /**
     * 备注
     */
    private String remark;

    /**
     * 乐观锁版本号
     */
    private Integer version;

    /**
     * 是否删除
     */
    private Byte isDeleted;

    /**
     * 创建时间
     */
    private Date createdAt;

    /**
     * 更新时间
     */
    private Date updatedAt;
}