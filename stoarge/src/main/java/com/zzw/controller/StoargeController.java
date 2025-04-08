package com.zzw.controller;

import com.zzw.entity.Storage;
import com.zzw.service.StoargeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/stoarge")
public class StoargeController {

    @Autowired
    private StoargeService stoargeService;

    @PostMapping("/selectAll")
    public List<Storage> selectAll() {
        List<Storage> storages =  stoargeService.selectAll();
        return storages;
    }

    @PostMapping("/queryStoargeBysku")
    @ResponseBody
    public int queryStoargeBysku(@RequestParam("sku") String sku){
        return stoargeService.selectByProductId(sku);
    }
}
