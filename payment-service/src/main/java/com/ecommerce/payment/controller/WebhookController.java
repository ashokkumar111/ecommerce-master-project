package com.ecommerce.payment.controller;


import com.ecommerce.payment.service.RazorPayWebhookService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.swing.text.html.parser.Entity;

@RestController
@RequestMapping("/api/payment")
@RequiredArgsConstructor
public class WebhookController {
    private final RazorPayWebhookService razorPayWebhookService;

    @PostMapping("/webhook/razorpay")
    public ResponseEntity<Void> webhook(@RequestHeader("x-razorpay-Signature") String signature, @RequestBody String payload){
        razorPayWebhookService.processWebhook(signature,payload);
        return ResponseEntity.ok().build();
    }
}
