package com.example.healthpreseervation.content.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@TableName("advertisement")
public class Advertisement implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;

    private String title;

    private String imageUrl;

    private String targetPage;

    private Integer status;

    private Integer sort;

    @TableLogic
    private Integer deleted;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}
