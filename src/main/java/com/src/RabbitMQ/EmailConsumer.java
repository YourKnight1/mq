package com.src.RabbitMQ;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

/**
 * 消费者（邮件服务）
 * @author mxf
 * @create_Time 2025-12-31
 */
@Component
public class EmailConsumer {

    @RabbitListener(queues = RabbitConfig.QUEUE_EMAIL)
    public void receive(String message) {
        System.out.println("📧 邮件服务收到消息：" + message);
    }
}

