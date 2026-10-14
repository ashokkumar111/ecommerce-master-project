package com.ecommerce.payment.service;

import com.ecommerce.payment.dto.GateWayOrderResponse;

import java.math.BigDecimal;

public interface PaymentGateway {
    GateWayOrderResponse createOrder(String orderId, BigDecimal amount);
}
