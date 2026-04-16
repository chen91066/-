package com.example.healthpreseervation;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.example.healthpreseervation.**.mapper")
public class HealthPreseervationApplication {

    public static void main(String[] args) {
        SpringApplication.run(HealthPreseervationApplication.class, args);
    }

}
