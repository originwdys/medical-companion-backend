package com.escort.vo;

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
public class PatientVO {

    /**
     * 就诊人ID
     */
    private Long id;

    /**
     * 姓名
     */
    private String name;

    /**
     * 手机号（已脱敏）
     */
    private String phone;

    /**
     * 身份证号（已脱敏）
     */
    private String idCard;

    /**
     * 性别：0女 1男
     */
    private Integer gender;

    /**
     * 与用户关系
     */
    private String relation;

    /**
     * 是否默认就诊人：0否 1是
     */
    private Integer isDefault;

    /**
     * 创建时间
     */
    private Date createdAt;
}
