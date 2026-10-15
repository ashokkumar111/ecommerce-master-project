package com.ecommerce.notification.cunsumer;

import com.ecommerce.notification.dto.NotificationEvent;
import com.ecommerce.notification.service.EmailService;
import com.ecommerce.notification.service.SmsService;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class NotificationConsumer {

    private final EmailService emailService;
    private final SmsService smsService;
    @KafkaListener(topics = "Notification-topic", groupId = "notification-group")
    public void consumeFunc(NotificationEvent event){
        if ("EMAIL".equals(event.getType())){
            emailService.sendMail(event.getEmail(),event.getSubject(),event.getEmail());
        }

        if ("SMS".equals(event.getType())){
            smsService.sendMessage(event.getMobile(),event.getMessage());
        }

    }

}
