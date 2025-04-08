package com.zzw.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zzw.entity.Order;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * @author ZZW
 * @date 2025/4/7
 * @description
 */
@Mapper
public interface OrderMapper extends BaseMapper<OrderMapper> {
    List<Order> selectAll();
}
