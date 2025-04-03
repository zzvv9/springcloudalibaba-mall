package com.zzw.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/stock")
public class StockController {

    @RequestMapping("/test")
    public String test() {
        System.out.println("teststock");
        return "teststock";
    }
}
