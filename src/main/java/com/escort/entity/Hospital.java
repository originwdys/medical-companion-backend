package com.escort.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 医院信息表
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@TableName("hospital")
public class Hospital {
    /**
     * 医院ID
     */
    private Long id;

    /**
     * 医院名称
     */
    private String name;

    /**
     * 医院等级（三甲/二甲）
     */
    private String level;

    /**
     * 医院类型（综合/专科）
     */
    private String type;

    /**
     * 地址
     */
    private String address;

    /**
     * 纬度
     */
    private BigDecimal latitude;

    /**
     * 经度
     */
    private BigDecimal longitude;

    /**
     * 状态：1启用 0禁用
     */
    private Integer status;

    /**
     * 创建时间
     */
    private LocalDateTime createdAt;

    /**
     * 更新时间
     */
    private LocalDateTime updatedAt;
}