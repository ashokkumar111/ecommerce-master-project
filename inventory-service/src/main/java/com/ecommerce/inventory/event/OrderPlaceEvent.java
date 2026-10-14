package com.ecommerce.inventory.event;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class OrderPlaceEvent {
    private String eventId;
    private String orderId;
    private String skuCode;
    private Integer quantity;
    private LocalDateTime eventTime;

}
