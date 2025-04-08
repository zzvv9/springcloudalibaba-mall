package com.zzw.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

/**
 * @author ZZW
 * @date 2025/4/4
 * @description
 */
@FeignClient(name = "mall-stoarge-service",path = "/stoarge")
public interface StoargeClient {

    @PostMapping("/queryStoargeBysku")
    @ResponseBody
    int queryStoargeBysku(@RequestParam("sku") String sku);

}
