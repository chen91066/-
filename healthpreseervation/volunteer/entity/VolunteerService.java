package com.example.healthpreseervation.volunteer.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.io.Serializable;

@Data
@TableName("volunteer_service")
public class VolunteerService implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;

    private Long volunteerId;

    private String serviceType;

    private String serviceContent;

    private String timeSlot;
}

