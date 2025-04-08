package com.zzw.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zzw.entity.Storage;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author ZZW
 * @date 2025/4/7
 * @description
 */
@Mapper
public interface StoargeMapper extends BaseMapper<StoargeMapper> {
    List<Storage> selectAll();

    int selectByProductId(@Param("sku") String sku);
}
