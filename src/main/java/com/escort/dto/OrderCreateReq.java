package com.escort.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 订单创建请求DTO
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Schema(description = "订单创建请求")
public class OrderCreateReq {
    @NotNull(message = "就诊人ID不能为空")
    @Schema(description = "就诊人ID", example = "1")
    private Long patientId;

    @NotNull(message = "医院ID不能为空")
    @Schema(description = "医院ID", example = "1")
    private Long hospitalId;

    @NotNull(message = "服务类型不能为空")
    @Schema(description = "服务类型", example = "0")
    private Integer serviceType;

    @NotNull(message = "订单总金额不能为空")
    @DecimalMin(value = "0.01", message = "订单金额必须大于0")
    @Schema(description = "订单总金额", example = "199.00")
    private BigDecimal totalAmount;

    @NotNull(message = "预约时间不能为空")
    @Future(message = "预约时间必须是未来时间")
    @Schema(description = "预约时间", example = "2026-06-01 10:00:00")
    private LocalDateTime appointmentTime;

    @NotNull(message = "联系人不能为空")
    @Schema(description = "联系人姓名", example = "张三")
    private String contactName;

    @NotNull(message = "联系电话不能为空")
    @Schema(description = "联系人电话", example = "13800000000")
    private String contactPhone;

    @Schema(description = "备注", example = "需要轮椅协助")
    private String remark;
}
