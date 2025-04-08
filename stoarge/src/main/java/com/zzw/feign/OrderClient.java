package com.zzw.feign;

import org.springframework.cloud.openfeign.FeignClient;

/**
 * @author ZZW
 * @date 2025/4/4
 * @description
 */
@FeignClient(name = "mall-order-service",path = "/order")
public interface OrderClient {

}
