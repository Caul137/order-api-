package com.queueobservability.order_api.messaging;


import com.queueobservability.order_api.config.RabbitMQConfig;
import com.queueobservability.order_api.model.Order;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
public class OrderProducer {

    private final RabbitTemplate rabbitTemplate;

    public OrderProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void send(Order order) {
        rabbitTemplate.convertAndSend(RabbitMQConfig.ORDER_QUEUE, order.getId());
    }

}
