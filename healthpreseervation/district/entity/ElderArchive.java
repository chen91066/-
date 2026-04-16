package com.example.healthpreseervation.district.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@TableName("elder_archive")
public class ElderArchive implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;

    private String name;

    private Integer age;

    private Integer gender;

    private String idCard;

    private Long districtId;

    private String address;

    private String livingStatus;

    private String selfCare;

    private String phone;

    private String allergy;

    private String medicalHistory;

    private String insurance;

    private String maritalStatus;

    @TableLogic
    private Integer deleted;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}

