package com.coolguys.order_manager.service;

import java.util.List;

import com.coolguys.order_manager.model.dto.OrderCreation;
import com.coolguys.order_manager.model.dto.OrderModification;
import com.coolguys.order_manager.model.entity.OrderEntity;

public interface OrderService {
    
    OrderEntity createOrder(OrderCreation orderCreation);

    OrderEntity updateOrder(Long id, OrderModification orderModification);

    void deleteOrder(Long id);

    OrderEntity getOrderById(Long id);

    List<OrderEntity> getAllOrders(Long userId);
}
