package com.example.healthpreseervation.system.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@TableName("sys_verify_code")
public class VerifyCode implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;
    
    private String target;
    
    private String code;
    
    private LocalDateTime expireTime;
    
    private Integer type;
    
    private Integer used;
    
    private LocalDateTime createTime;
}
