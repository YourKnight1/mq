package com.src.RabbitMQ;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 下单接口（Controller）
 * @author mxf
 * @create_Time 2025-12-31
 */
@RestController
@RequestMapping("/order")
public class OrderController {

    @Autowired
    private OrderProducer orderProducer;

    @PostMapping("/create")
    public String createOrder() {
        Long orderId = System.currentTimeMillis(); // 模拟订单ID
        orderProducer.sendOrderMessage(orderId);
        return "下单成功，订单ID：" + orderId;
    }
}
