package com.ecommerce.order.event;

import lombok.*;
import org.springframework.web.bind.annotation.GetMapping;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Data
public class OrderPlaceEvent {
    private String eventId;
    private String orderId;
    private String skuCode;
    private Integer quantity;
    private LocalDateTime eventTime;


}
