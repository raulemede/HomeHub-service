package com.homehub.tenantlease;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class TenantLeaseServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(TenantLeaseServiceApplication.class, args);
    }
}
