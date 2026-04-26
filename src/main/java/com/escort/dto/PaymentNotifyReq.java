package com.escort.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Schema(description = "支付回调请求（占位）")
public class PaymentNotifyReq {
    @NotBlank(message = "订单号不能为空")
    @Schema(description = "订单号", example = "ORD1710000000000ABCD")
    private String orderNo;

    @NotBlank(message = "支付流水号不能为空")
    @Schema(description = "支付流水号", example = "PAY1710000000000ABCD")
    private String payNo;

    @NotNull(message = "支付金额不能为空")
    @DecimalMin(value = "0.01", message = "支付金额必须大于0")
    @Schema(description = "支付金额", example = "199.00")
    private BigDecimal payAmount;

    @Schema(description = "回调原始数据（透传存档）")
    private String rawData;
}
