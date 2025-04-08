package com.zzw.service.Impl;

import com.zzw.entity.Storage;
import com.zzw.mapper.StoargeMapper;
import com.zzw.service.StoargeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author ZZW
 * @date 2025/4/7
 * @description
 */
@Service
public class StoargeServiceImpl implements StoargeService {

    @Autowired
    private StoargeMapper stoargeMapper;

    @Override
    public List<Storage> selectAll() {
        return stoargeMapper.selectAll();
    }

    @Override
    public int selectByProductId(String sku) {
        return stoargeMapper.selectByProductId(sku);
    }
}
