package com.example.healthpreseervation.volunteer.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("volunteer")
public class Volunteer implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;

    private String name;

    private Integer gender;

    private String nation;

    private Integer age;

    private String idCard;

    private String phone;

    private String address;

    private String community;

    private Integer weekendAccept;

    private Integer hasCertificate;

    private Integer auditStatus;

    private Integer blackStatus;

    private BigDecimal totalHours;

    private Integer totalOrders;

    private BigDecimal star;

    private Integer complaintCount;

    @TableLogic
    private Integer deleted;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}

