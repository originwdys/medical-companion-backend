package com.escort.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 订单创建请求DTO
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrderCreateReq {

    /**
     * 就诊人ID
     */
    @NotNull(message = "就诊人ID不能为空")
    private Long patientId;

    /**
     * 医院ID
     */
    @NotNull(message = "医院ID不能为空")
    private Long hospitalId;

    /**
     * 服务类型（1陪诊 2代办等）
     */
    @NotNull(message = "服务类型不能为空")
    private Integer serviceType;

    /**
     * 订单总金额
     */
    @NotNull(message = "订单总金额不能为空")
    @DecimalMin(value = "0.01", message = "订单金额必须大于0")
    private BigDecimal totalAmount;

    /**
     * 预约时间
     */
    @NotNull(message = "预约时间不能为空")
    @Future(message = "预约时间必须是未来时间")
    private Date appointmentTime;

    /**
     * 联系人
     */
    @NotNull(message = "联系人不能为空")
    private String contactName;

    /**
     * 联系电话
     */
    @NotNull(message = "联系电话不能为空")
    private String contactPhone;

    /**
     * 备注
     */
    private String remark;
}
