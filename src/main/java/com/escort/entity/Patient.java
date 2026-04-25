package com.escort.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 * 就诊人表
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@TableName("patient")
public class Patient {
    /**
     * 就诊人ID
     */
    private Long id;

    /**
     * 所属用户ID
     */
    private Long userId;

    /**
     * 姓名
     */
    private String name;

    /**
     * 手机号
     */
    @com.fasterxml.jackson.databind.annotation.JsonSerialize(using = com.escort.config.PhoneMaskSerializer.class)
    private String phone;

    /**
     * 身份证号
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
     * 是否默认就诊人
     */
    private Integer isDefault;

    /**
     * 创建时间
     */
    private Date createdAt;

    /**
     * 更新时间
     */
    private Date updatedAt;
}