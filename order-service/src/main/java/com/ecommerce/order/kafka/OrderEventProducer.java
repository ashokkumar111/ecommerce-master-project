package com.ecommerce.order.kafka;

import com.ecommerce.order.event.OrderPlaceEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;


/**
 * in send method we are passing three parameter which are
 * topic name,key, value
 * Example:-kafkaTemplate.send("topic_name","key","value");
 **/


/*
@Service
public class OrderEventProducer {
    public KafkaTemplate<String, OrderPlaceEvent> kafkaTemplate;

    public OrderEventProducer(KafkaTemplate<String, OrderPlaceEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendOrderEvent(OrderPlaceEvent event) {
        kafkaTemplate.send(
                "order-event",
                String.valueOf(event.getOrderId()),
                event
        );
    }
}*/
