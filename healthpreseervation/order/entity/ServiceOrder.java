package com.example.healthpreseervation.order.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("service_order")
public class ServiceOrder implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;

    private String orderNo;

    private Integer orderStatus;

    private Integer payStatus;

    private String elderName;

    private Long volunteerId;

    private String volunteerName;

    private String contactName;

    private String contactPhone;

    private String specialNote;

    private LocalDateTime serviceTime;

    private LocalDateTime signInTime;

    private LocalDateTime signOutTime;

    private BigDecimal rating;

    private String complaint;

    private Integer visitStatus;

    @TableLogic
    private Integer deleted;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}

