package com.example.healthpreseervation.system.dto;

import lombok.Data;
import java.io.Serializable;

@Data
public class LoginRequest implements Serializable {
    private String account;
    private String password;
    private String captcha;
    private Integer userType;
}
