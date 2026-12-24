package com.ecommerce.order.service.impl;

import com.ecommerce.order.client.InventoryFeignClient;
import com.ecommerce.order.dto.InventoryResponse;
import com.ecommerce.order.dto.OrderRequest;
import com.ecommerce.order.dto.OrderResponse;
import com.ecommerce.order.entity.Order;
import com.ecommerce.order.event.OrderPlaceEvent;

import com.ecommerce.order.kafka.OrderEventProducer;
import com.ecommerce.order.mapper.OrderMapper;
import com.ecommerce.order.repository.OrderRepository;
import com.ecommerce.order.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {
    private final OrderRepository orderRepository;
    private final OrderMapper orderMapper;
    private final InventoryFeignClient inventoryFeignClient;
    private final OrderEventProducer eventProducer;

    @Override
    public OrderResponse PlaceOrder(OrderRequest request) {
       InventoryResponse inventory= inventoryFeignClient.isInStock(request.getSkuCode());
       if (!inventory.isInStock()){
           throw new RuntimeException("Product is out of stock");
       }

        Order order= orderMapper.toEntity(request);
        String orderId=UUID.randomUUID().toString();
        order.setOrderNumber(orderId);
        order.setOrderStatus("CREATED");
        orderRepository.save(order);

        /** below code for produce event **/
        OrderPlaceEvent event=new OrderPlaceEvent();
        event.setEventId(UUID.randomUUID().toString());
        event.setOrderId(orderId);
        event.setSkuCode(request.getSkuCode());
        event.setQuantity(request.getQuantity());
        event.setEventTime(LocalDateTime.now());
        eventProducer.sendOrderEvent(event);

        return orderMapper.toResponse(order);
    }
}