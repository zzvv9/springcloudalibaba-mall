package com.zzw.service;

import com.zzw.entity.Storage;

import java.util.List;

/**
 * @author ZZW
 * @date 2025/4/7
 * @description
 */
public interface StoargeService {
    List<Storage> selectAll();

    int selectByProductId(String sku);
}
