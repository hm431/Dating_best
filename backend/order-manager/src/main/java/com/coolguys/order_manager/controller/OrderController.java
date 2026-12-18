package com.coolguys.order_manager.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.coolguys.order_manager.model.dto.OrderCreation;
import com.coolguys.order_manager.model.dto.OrderModification;
import com.coolguys.order_manager.model.entity.OrderEntity;
import com.coolguys.order_manager.service.OrderService;
import com.coolguys.order_manager.utility.OrderPathUtilities;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping(path = OrderPathUtilities.ORDERS_PATH)
public class OrderController {

    private final OrderService orderService;

    @GetMapping(OrderPathUtilities.ORDER_PATH)
    public OrderEntity getOrderById(@PathVariable final Long id) {
        return orderService.getOrderById(id);
    }

    @PostMapping(OrderPathUtilities.CREATE_ORDER_PATH)
    public OrderEntity createOrder(@RequestBody final OrderCreation orderCreation) {
        return orderService.createOrder(orderCreation);
    }

    @PutMapping(OrderPathUtilities.ORDER_PATH)
    public OrderEntity updateOrder(@PathVariable final Long id, @RequestBody final OrderModification orderModification) {
        return orderService.updateOrder(id, orderModification);
    }

    @DeleteMapping(OrderPathUtilities.ORDER_PATH)
    public void deleteOrder(@PathVariable final Long id) {
        orderService.deleteOrder(id);
    }

    @GetMapping(OrderPathUtilities.USER_ORDERS_PATH)
    public List<OrderEntity> getUserOrders(@PathVariable final Long userId) {
        return orderService.getAllOrders(userId);
    }
}

