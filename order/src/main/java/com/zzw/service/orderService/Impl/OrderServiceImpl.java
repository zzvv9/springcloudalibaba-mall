package com.zzw.service.orderService.Impl;

import com.zzw.entity.Order;
import com.zzw.mapper.OrderMapper;
import com.zzw.service.orderService.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author ZZW
 * @date 2025/4/7
 * @description
 */
@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderMapper orderMapper;


    @Override
    public List<Order> selectAlL() {
        List<Order> orders = orderMapper.selectAll();
        return orders;
    }

}
