package com.src.RabbitMQ;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

/**
 * 消费者（短信服务）
 * @author mxf
 * @create_Time 2025-12-31
 */
@Component
public class SmsConsumer {

    @RabbitListener(queues = RabbitConfig.QUEUE_SMS)
    public void receive(String message) {
        System.out.println("📱 短信服务收到消息：" + message);
    }
}
