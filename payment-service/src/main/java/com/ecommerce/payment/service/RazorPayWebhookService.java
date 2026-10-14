package com.ecommerce.payment.service;

import com.ecommerce.payment.client.InventoryClient;
import com.ecommerce.payment.client.OrderClient;
import com.ecommerce.payment.entity.Payment;
import com.ecommerce.payment.enums.PaymentStatus;
import com.ecommerce.payment.repository.PaymentRepository;
import com.razorpay.Utils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

/**
 * @Slf4j:-Simple login fassad for Java, eska use basically
 * production debugging ke liye kiya jata hai becouse in production environment
 * me debugger nhi hota hai esliye hum Slf4j ka use krke logs manage kr kkte hai
 **/
@Service
@RequiredArgsConstructor
@Slf4j
public class RazorPayWebhookService {
    private final PaymentRepository paymentRepository;
    private final OrderClient orderClient;
    private final InventoryClient inventoryClient;
    @Value("${razorpay.webhook-secret}")
    private String webhookSecret;

    public void processWebhook(String signature, String payLoad) {
        verifySignature(signature, payLoad);
        JSONObject event = new JSONObject(payLoad);
        String eventType = event.getString("event");
        log.info("Received RazorpayWebhook event ", eventType);
        switch (eventType) {
            case "payment.captured" -> handlePaymentSuccess(event);
            case "payment.failed" -> handlePaymentFailure(event);
            default -> log.warn("inhandle razorpay event ", eventType);
        }
    }
    private void handlePaymentSuccess(JSONObject event) {
        JSONObject paymentEntity = extractPaymentEntity(event);
        String razorPayOrderId = paymentEntity.getString("order_id");
        String razorPayPaymentId = paymentEntity.getString("id");

        Payment payment = paymentRepository.findByTransactionId(razorPayOrderId).orElseThrow(() -> new IllegalStateException("Payment not found for RazorpayId " + razorPayOrderId));
        payment.setPaymentStatus(PaymentStatus.SUCCESS);
        payment.setGatewayPaymentId(razorPayPaymentId);

        orderClient.confirmOrder(payment.getOrderId());
        inventoryClient.commitInventory(payment.getOrderId());
    }
    private void handlePaymentFailure(JSONObject event) {
        JSONObject paymentEntity = extractPaymentEntity(event);
        String razorPayOrderId = paymentEntity.getString("order_id");
        /**Razorpay ne jo razorPayOrderId  get ki h bo hamare system me transactionId ke name se save h**/
        Payment payment = paymentRepository.findByTransactionId(razorPayOrderId).orElseThrow(() -> new IllegalStateException("Payment not found for this razorpay order id " + razorPayOrderId));
        payment.setPaymentStatus(PaymentStatus.FAILED);
        inventoryClient.rollbackInventory(payment.getOrderId());
        orderClient.failOrder(payment.getOrderId());
    }
    private JSONObject extractPaymentEntity(JSONObject event) {
        return event.getJSONObject("payLoad")
                .getJSONObject("payment")
                .getJSONObject("entity");
    }

    private void verifySignature(String signature, String payLoad) {
        try {
            Utils.verifyWebhookSignature(payLoad, signature, webhookSecret);
        } catch (Exception e) {
            log.error("invalid razorpay webhook signature ");
            throw new SecurityException("invalid razorpay webhook signature");
        }
    }
}
