package com.example.healthpreseervation.system.dto;

import lombok.Data;
import java.io.Serializable;

@Data
public class LoginResponse implements Serializable {
    private String token;
    private Long adminId;
    private Long userId;
    private String username;
    private Integer userType;
}
