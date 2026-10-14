package com.ecommerce.payment.service;

import com.ecommerce.payment.dto.PaymentResponse;
import com.ecommerce.payment.dto.PaymentStatusUpdateRequest;
import com.ecommerce.payment.dto.RequestPayment;
import com.ecommerce.payment.entity.Payment;
import com.ecommerce.payment.enums.PaymentStatus;
import com.ecommerce.payment.exception.PaymentNotFoundException;
import com.ecommerce.payment.repository.PaymentRepository;
import com.ecommerce.payment.utils.TransactionGenerator;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Transactional
public class PaymentServiceImpl implements PaymentService {
    private final PaymentRepository paymentRepository;

    @Override
    public PaymentResponse createPayment(RequestPayment requestPayment) {
        Payment payment = Payment.builder()
                .orderId(requestPayment.getOrderId())
                .amount(requestPayment.getAmount())
                .paymentMethod(requestPayment.getPaymentMethod())
                .paymentStatus(PaymentStatus.PENDING)
                .transactionId(TransactionGenerator.generate())
                .build();
        Payment paymentSaved = paymentRepository.save(payment);
        return mapToResponse(paymentSaved);
    }
    @Override
    public PaymentResponse getPaymentByOrderId(String orderId) {
        Payment payment = paymentRepository.findByOrderId(orderId).orElseThrow(() -> new PaymentNotFoundException("Payment not found for this order id: " + orderId));
        return mapToResponse(payment);
    }
    @Override
    public PaymentResponse updatePaymentStatus(Long paymentId, PaymentStatusUpdateRequest paymentStatusUpdateRequest) {
        Payment payment = paymentRepository.findById(paymentId).orElseThrow(() -> new PaymentNotFoundException("Payment not found for this id:" + paymentId));
        payment.setPaymentStatus(paymentStatusUpdateRequest.getPaymentStatus());
        Payment savedPayment = paymentRepository.save(payment);
        return mapToResponse(savedPayment);
    }
    private PaymentResponse mapToResponse(Payment payment) {
        return new PaymentResponse(
                payment.getId(),
                payment.getOrderId(),
                payment.getAmount(),
                payment.getPaymentStatus(),
                payment.getTransactionId()
        );
    }
}
