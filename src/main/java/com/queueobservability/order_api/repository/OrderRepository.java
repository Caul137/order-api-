package com.queueobservability.order_api.repository;

import com.queueobservability.order_api.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
