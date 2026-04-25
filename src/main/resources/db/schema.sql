-- 1. 用户表 user
CREATE TABLE user (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '用户ID',
    open_id VARCHAR(64) NOT NULL COMMENT '微信openid',
    union_id VARCHAR(64) COMMENT '微信unionid',
    nickname VARCHAR(64) COMMENT '昵称',
    avatar VARCHAR(255) COMMENT '头像URL',
    phone VARCHAR(20) COMMENT '手机号',
    status TINYINT DEFAULT 1 COMMENT '状态：1正常 0禁用',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',

    UNIQUE KEY uk_open_id (open_id),
    INDEX idx_phone (phone)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- 2. 医院信息表 hospital
CREATE TABLE hospital (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '医院ID',
    name VARCHAR(128) NOT NULL COMMENT '医院名称',
    level VARCHAR(32) COMMENT '医院等级（三甲/二甲）',
    type VARCHAR(32) COMMENT '医院类型（综合/专科）',
    address VARCHAR(255) COMMENT '地址',
    latitude DECIMAL(10,6) COMMENT '纬度',
    longitude DECIMAL(10,6) COMMENT '经度',
    status TINYINT DEFAULT 1 COMMENT '状态：1启用 0禁用',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',

    INDEX idx_name (name)
) ENGINE=InnoDB COMMENT='医院信息表';

-- 3. 就诊人表 patient
CREATE TABLE patient (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '就诊人ID',
    user_id BIGINT NOT NULL COMMENT '所属用户ID',
    name VARCHAR(64) COMMENT '姓名',
    phone VARCHAR(20) COMMENT '手机号',
    id_card VARCHAR(32) COMMENT '身份证号',
    gender TINYINT COMMENT '性别：0女 1男',
    relation VARCHAR(32) COMMENT '与用户关系',
    is_default TINYINT DEFAULT 0 COMMENT '是否默认就诊人',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',

    INDEX idx_user_id (user_id)
) ENGINE=InnoDB COMMENT='就诊人表';

-- 4. 陪诊员表 companion
CREATE TABLE companion (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '陪诊员ID',
    name VARCHAR(64) COMMENT '姓名',
    phone VARCHAR(20) COMMENT '手机号',
    id_card VARCHAR(32) COMMENT '身份证',
    level VARCHAR(32) COMMENT '等级（初级/高级）',
    status TINYINT DEFAULT 1 COMMENT '状态：1在职 0离线',
    rating DECIMAL(2,1) DEFAULT 5.0 COMMENT '评分',
    service_count INT DEFAULT 0 COMMENT '服务次数',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',

    INDEX idx_status (status)
) ENGINE=InnoDB COMMENT='陪诊员表';

-- 5. 订单主表 order_main
CREATE TABLE order_main (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '订单ID',

    order_no VARCHAR(64) NOT NULL COMMENT '订单号（唯一）',

    user_id BIGINT NOT NULL COMMENT '用户ID',
    patient_id BIGINT NOT NULL COMMENT '就诊人ID',
    hospital_id BIGINT NOT NULL COMMENT '医院ID',

    service_type TINYINT NOT NULL COMMENT '服务类型（1陪诊 2代办等）',

    status TINYINT NOT NULL COMMENT '订单状态（待支付/已支付/服务中/完成/关闭/退款）',
    pay_status TINYINT DEFAULT 0 COMMENT '支付状态：0未支付 1已支付',

    total_amount DECIMAL(10,2) NOT NULL COMMENT '订单总金额',
    pay_amount DECIMAL(10,2) COMMENT '实际支付金额',

    appointment_time DATETIME COMMENT '预约时间',

    contact_name VARCHAR(64) COMMENT '联系人',
    contact_phone VARCHAR(20) COMMENT '联系电话',

    remark VARCHAR(255) COMMENT '备注',

    version INT DEFAULT 0 COMMENT '乐观锁版本号',

    is_deleted TINYINT DEFAULT 0 COMMENT '是否删除',

    created_at DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',

    UNIQUE KEY uk_order_no (order_no),
    INDEX idx_user_status (user_id, status),
    INDEX idx_status_created (status, created_at),
    INDEX idx_hospital (hospital_id)
) ENGINE=InnoDB COMMENT='订单主表';

-- 6. 订单-陪诊员关系表 order_companion
CREATE TABLE order_companion (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    order_id BIGINT NOT NULL COMMENT '订单ID',
    companion_id BIGINT NOT NULL COMMENT '陪诊员ID',
    status TINYINT DEFAULT 1 COMMENT '状态',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',

    UNIQUE KEY uk_order (order_id),
    INDEX idx_companion (companion_id)
) ENGINE=InnoDB COMMENT='订单-陪诊员关系表';

-- 7. 订单状态流转日志 order_log
CREATE TABLE order_log (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '日志ID',
    order_id BIGINT NOT NULL COMMENT '订单ID',
    from_status TINYINT COMMENT '原状态',
    to_status TINYINT COMMENT '目标状态',
    operator VARCHAR(64) COMMENT '操作人',
    remark VARCHAR(255) COMMENT '备注',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',

    INDEX idx_order (order_id)
) ENGINE=InnoDB COMMENT='订单状态流转日志';

-- 8. 支付记录表 payment
CREATE TABLE payment (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '支付ID',
    order_id BIGINT NOT NULL COMMENT '订单ID',
    order_no VARCHAR(64) COMMENT '订单号',
    pay_no VARCHAR(64) COMMENT '支付流水号',
    pay_channel VARCHAR(32) COMMENT '支付渠道（微信/支付宝）',
    pay_amount DECIMAL(10,2) COMMENT '支付金额',
    pay_status TINYINT COMMENT '支付状态：0未支付 1已支付',
    notify_data TEXT COMMENT '支付回调原始数据',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',

    UNIQUE KEY uk_pay_no (pay_no),
    INDEX idx_order (order_id)
) ENGINE=InnoDB COMMENT='支付记录表';

-- 9. 订单评价表 rating
CREATE TABLE rating (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '评价ID',
    order_id BIGINT NOT NULL COMMENT '订单ID',
    user_id BIGINT COMMENT '用户ID',
    score TINYINT COMMENT '评分（1-5）',
    content VARCHAR(500) COMMENT '评价内容',
    tags VARCHAR(255) COMMENT '标签（逗号分隔）',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',

    UNIQUE KEY uk_order (order_id),
    INDEX idx_user (user_id)
) ENGINE=InnoDB COMMENT='订单评价表';