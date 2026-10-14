package com.ecommerce.payment.service;

import com.ecommerce.payment.dto.GateWayOrderResponse;
import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import lombok.RequiredArgsConstructor;
import org.json.JSONObject;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class RazorpayPaymentGatewayImpl implements PaymentGateway {

    private final RazorpayClient razorpayClient;

    @Override
    public GateWayOrderResponse createOrder(String orderId, BigDecimal amount) {
        try {
            JSONObject options = new JSONObject();
            options.put("amount", amount.multiply(BigDecimal.valueOf(100))); //rupay convert in pase
            options.put("currency", "INR");
            options.put("receipt", orderId);
            Order order = razorpayClient.orders.create(options);
            return new GateWayOrderResponse(
                    order.get("id"),
                    order.get("currency"),
                    amount,
                    order.get("status"),
                    "RAZORPAY");
        } catch (RazorpayException e) {
            throw new IllegalStateException("Razorpay order created failed");
        }
    }
}
