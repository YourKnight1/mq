package com.src.RabbitMQ;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


/**
 * 生产者（下单成功发送消息）
 * @author mxf
 * @create_Time 2025-12-31
 */
@Service
public class OrderProducer {

    @Autowired
    private RabbitTemplate rabbitTemplate;

    public void sendOrderMessage(Long orderId) {
        rabbitTemplate.convertAndSend(
                RabbitConfig.EXCHANGE,
                "order.sms",
                "订单 " + orderId + " 需要发送短信"
        );

        rabbitTemplate.convertAndSend(
                RabbitConfig.EXCHANGE,
                "order.email",
                "订单 " + orderId + " 需要发送邮件"
        );
    }
}
