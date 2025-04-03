package com.zzw.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/order")
public class OrderController {

    @RequestMapping("/test")
    public String test(){
        System.out.println("testorder");
        return "testorder";
    }
}
