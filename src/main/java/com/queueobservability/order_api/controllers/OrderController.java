package com.queueobservability.order_api.controllers;

import com.queueobservability.order_api.dto.OrderRequest;
import com.queueobservability.order_api.model.Order;
import com.queueobservability.order_api.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Order createOrder(@Valid @RequestBody OrderRequest request){
        return  orderService.createOrder(request);
    }
}
