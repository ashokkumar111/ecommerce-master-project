package com.ecommerce.inventory.consumer;

import com.ecommerce.inventory.event.OrderPlaceEvent;
import com.ecommerce.inventory.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;


@Component
@RequiredArgsConstructor
public class OrderEventConsumer {
    private final InventoryService inventoryService;
    @KafkaListener(topics = "order-event",groupId = "inventory-group")
    public void consume(OrderPlaceEvent event){
        //inventoryService.updateStock(event);
        System.out.println("@KafkaListener method calling..............---------------------------"+event.toString());
    }

}
