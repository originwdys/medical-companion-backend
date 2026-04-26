package com.escort.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 订单响应VO
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Schema(description = "订单响应")
public class OrderVO {

    @Schema(description = "订单ID", example = "1")
    private Long id;

    @Schema(description = "订单号", example = "ORD202604260001")
    private String orderNo;

    @Schema(description = "服务类型：1陪诊 2代办等", example = "1")
    private Integer serviceType;

    @Schema(description = "订单状态", example = "1")
    private Integer status;

    @Schema(description = "支付状态：0未支付 1已支付", example = "1")
    private Integer payStatus;

    @Schema(description = "订单总金额", example = "199.00")
    private BigDecimal totalAmount;

    @Schema(description = "实际支付金额", example = "199.00")
    private BigDecimal payAmount;

    @Schema(description = "预约时间", example = "2026-06-01 10:00:00")
    private LocalDateTime appointmentTime;

    @Schema(description = "联系人", example = "张三")
    private String contactName;

    @Schema(description = "联系电话", example = "13800000000")
    private String contactPhone;

    @Schema(description = "备注", example = "需要轮椅协助")
    private String remark;

    @Schema(description = "创建时间", example = "2026-04-26 10:00:00")
    private LocalDateTime createdAt;
}
