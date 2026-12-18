package com.coolguys.order_manager.service.implementation;

import java.util.List;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

import com.coolguys.order_manager.exception.OrderAlreadyExistsException;
import com.coolguys.order_manager.exception.OrderNotFoundException;
import com.coolguys.order_manager.mapper.OrderMapper;
import com.coolguys.order_manager.model.dto.OrderCreation;
import com.coolguys.order_manager.model.dto.OrderModification;
import com.coolguys.order_manager.model.entity.OrderEntity;
import com.coolguys.order_manager.repository.OrderRepository;
import com.coolguys.order_manager.service.OrderService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional(isolation = Isolation.READ_COMMITTED)
public class OrderSeviceImpl implements OrderService {

    private final OrderRepository orderRepository;

    private final OrderMapper orderMapper;

    @Override
    public OrderEntity getOrderById(final Long orderId) {
        log.info("Getting order with id: {}", orderId);
        return orderRepository.findById(orderId)
            .orElseThrow(() -> new OrderNotFoundException(orderId));
    }

    @Override
    public OrderEntity createOrder(final OrderCreation orderCreation) {
        log.info("Creating order with event id: {}", orderCreation.eventId());
        existsByEventId(orderCreation.eventId());
        var orderEntity = orderMapper.toEntity(orderCreation);

        try {
            orderEntity = orderRepository.save(orderEntity);
        } catch (final DataIntegrityViolationException e) {
            log.error("Error creating order: {}", e.getMessage());
            throw new OrderAlreadyExistsException(orderCreation.eventId());
        }

        return orderEntity;
    }
    
    @Override
    public OrderEntity updateOrder(final Long orderId, final OrderModification orderModification) {
        log.info("Updating order with id: {}", orderId);
        existsByEventId(orderModification.eventId());
        var orderEntity = getOrderById(orderId);    
        orderMapper.applyModification(orderModification, orderEntity);

        return orderRepository.save(orderEntity);
    }

    @Override
    public void deleteOrder(final Long orderId) {
        log.info("Deleting order with id: {}", orderId);
        orderRepository.deleteById(orderId);
    }

    @Override
    public List<OrderEntity> getAllOrders(final Long userId) {
        log.info("Getting all orders for user id: {}", userId);
        return orderRepository.findAllByUserIdsContaining(userId);
    }

    private void existsByEventId(final Long eventId) {
        log.info("Checking if order exists with event id: {}", eventId);
        if (orderRepository.existsByEventId(eventId)) {
            throw new OrderAlreadyExistsException(eventId);
        }
    }
}
