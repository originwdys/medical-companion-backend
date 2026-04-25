package com.escort.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 就诊人保存请求DTO
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PatientSaveReq {

    /**
     * 就诊人ID（更新时必填，创建时不填）
     */
    private Long id;

    /**
     * 姓名
     */
    @NotBlank(message = "姓名不能为空")
    private String name;

    /**
     * 手机号
     */
    @NotBlank(message = "手机号不能为空")
    @Pattern(regexp = "^1[3-9]\\d{9}$", message = "手机号格式不正确")
    private String phone;

    /**
     * 身份证号
     */
    @NotBlank(message = "身份证号不能为空")
    @Pattern(regexp = "^[1-9]\\d{5}(18|19|20)\\d{2}(0[1-9]|1[0-2])(0[1-9]|[12]\\d|3[01])\\d{3}[\\dXx]$",
            message = "身份证号格式不正确")
    private String idCard;

    /**
     * 性别：0女 1男
     */
    @NotNull(message = "性别不能为空")
    private Integer gender;

    /**
     * 与用户关系（如：本人、父母、子女等）
     */
    @NotBlank(message = "与用户关系不能为空")
    private String relation;

    /**
     * 是否默认就诊人：0否 1是
     */
    private Integer isDefault;
}
