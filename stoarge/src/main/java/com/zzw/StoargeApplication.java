package com.zzw;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
//开启注册中心（可加可不加）
//@EnableDiscoveryClient
//开启Openfeign
@EnableFeignClients
public class StoargeApplication {
    public static void main(String[] args) {
        SpringApplication.run(StoargeApplication.class, args);
    }
}
