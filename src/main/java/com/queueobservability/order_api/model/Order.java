package com.queueobservability.order_api.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;


@Getter
@Setter
@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String product;

    private Integer quantity;

    private String status;

    private LocalDateTime createdAt;

    public Order() {
    }

    public Order(String product, Integer quantity) {
        this.product = product;
        this.quantity = quantity;
        this.status = "PENDING";
        this.createdAt = LocalDateTime.now();
    }


}
