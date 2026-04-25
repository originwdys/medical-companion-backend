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
    @NotNull(message = "就诊人ID不能为空")
    private Long patientId;

    @NotNull(message = "医院ID不能为空")
    private Long hospitalId;

    @NotNull(message = "服务类型不能为空")
    private Integer serviceType;

    @NotNull(message = "订单总金额不能为空")
    @DecimalMin(value = "0.01", message = "订单金额必须大于0")
    private BigDecimal totalAmount;

    @NotNull(message = "预约时间不能为空")
    @Future(message = "预约时间必须是未来时间")
    private Date appointmentTime;

    @NotNull(message = "联系人不能为空")
    private String contactName;

    @NotNull(message = "联系电话不能为空")
    private String contactPhone;

    private String remark;
}
