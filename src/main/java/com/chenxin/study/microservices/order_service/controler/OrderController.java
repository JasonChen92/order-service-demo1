package com.chenxin.study.microservices.order_service.controler;

import com.chenxin.study.microservices.order_service.service.UserFeign;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/order")
public class OrderController {
    @Autowired
    private UserFeign userFeign;

    @GetMapping("/get")
    public String getOrder() {
        String username = userFeign.getUsername(1);
        return "订单信息 → " + username;
    }
}
