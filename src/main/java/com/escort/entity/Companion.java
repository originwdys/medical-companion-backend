package com.escort.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 陪诊员表
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@TableName("companion")
public class Companion {
    /**
     * 陪诊员ID
     */
    private Long id;

    /**
     * 姓名
     */
    private String name;

    /**
     * 手机号
     */
    private String phone;

    /**
     * 身份证
     */
    private String idCard;

    /**
     * 等级（初级/高级）
     */
    private String level;

    /**
     * 状态：1在职 0离线
     */
    private Integer status;

    /**
     * 评分
     */
    private BigDecimal rating;

    /**
     * 服务次数
     */
    private Integer serviceCount;

    /**
     * 创建时间
     */
    private LocalDateTime createdAt;
}