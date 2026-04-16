package com.example.healthpreseervation.order.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.io.Serializable;

@Data
@TableName("order_photos")
public class OrderPhotos implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;
    
    private Long orderId;
    
    private String photoUrl;
}
