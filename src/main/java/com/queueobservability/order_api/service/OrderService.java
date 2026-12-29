package com.queueobservability.order_api.service;


import com.queueobservability.order_api.dto.OrderRequest;
import com.queueobservability.order_api.messaging.OrderProducer;
import com.queueobservability.order_api.model.Order;
import com.queueobservability.order_api.repository.OrderRepository;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
    private final OrderRepository orderRepository;
    private final OrderProducer orderProducer;

    public OrderService(
            OrderRepository orderRepository,
            OrderProducer orderProducer
    ) {
        this.orderRepository = orderRepository;
        this.orderProducer = orderProducer;
    }

    public Order createOrder(OrderRequest request) {

        Order order = new Order(
                request.product(),
                request.quantity()
        );

        Order savedOrder = orderRepository.save(order);

        orderProducer.send(savedOrder);

        return savedOrder;
    }

}
