package com.example.healthpreseervation.volunteer.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.io.Serializable;

@Data
@TableName("volunteer_id_card_images")
public class VolunteerIdCardImages implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;

    private Long volunteerId;

    private String frontUrl;

    private String backUrl;

    private String handHoldUrl;
}
