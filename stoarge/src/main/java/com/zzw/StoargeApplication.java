package com.zzw;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
//开启注册中心（可加可不加）
@EnableDiscoveryClient
public class StoargeApplication {
    public static void main(String[] args) {
        SpringApplication.run(StoargeApplication.class, args);
    }
}
