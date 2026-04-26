package com.escort.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 * 就诊人响应VO
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Schema(description = "就诊人响应")
public class PatientVO {

    @Schema(description = "就诊人ID", example = "1")
    private Long id;

    @Schema(description = "姓名", example = "李四")
    private String name;

    @Schema(description = "手机号（已脱敏）", example = "138****0000")
    private String phone;

    @Schema(description = "身份证号（已脱敏）", example = "110101**********234")
    private String idCard;

    @Schema(description = "性别：0女 1男", example = "1")
    private Integer gender;

    @Schema(description = "与用户关系", example = "本人")
    private String relation;

    @Schema(description = "是否默认就诊人：0否 1是", example = "1")
    private Integer isDefault;

    @Schema(description = "创建时间", example = "2026-04-26T10:00:00.000+08:00")
    private Date createdAt;
}
