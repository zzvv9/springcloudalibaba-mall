package com.zzw.controller;

import com.zzw.entity.Order;
import com.zzw.feign.StoargeClient;
import com.zzw.service.orderService.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/order")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @Autowired
    @Lazy
    StoargeClient stoargeClient;

    @PostMapping("/selectAll")
    public List<Order> selectAll(){
      List<Order> orders =  orderService.selectAlL();
        return orders;
    }

    /**
     * @description 根据商品id查询库存数量
     * @param * @param null
     * @return
     * @author ZZW
     * @date 2025-04-07 16:27:41
     */
    @PostMapping("/queryStoargeByProductId")
    @ResponseBody
    public int queryStoargeByProductId(@RequestBody Map<String, String> request){
        return stoargeClient.queryStoargeBysku(request.get("sku"));
    }
}
