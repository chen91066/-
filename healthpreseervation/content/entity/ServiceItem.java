package com.example.healthpreseervation.content.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("service_item")
public class ServiceItem implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;

    private String type;

    private String content;

    private Integer openToVolunteer;

    private Integer requireCert;

    private String mainImage;

    private String thumbImage;

    private String intro;

    private BigDecimal price;

    private String detailHtml;

    private Integer status;

    @TableLogic
    private Integer deleted;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}

