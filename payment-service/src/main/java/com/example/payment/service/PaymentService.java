package com.example.payment.service;

import com.example.common.dto.ProcessPaymentCommand;
import com.example.payment.entity.Payment;
import com.example.payment.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository repository;

    public void processPayment(
            ProcessPaymentCommand command) {

        Payment payment =
                Payment.builder()
                        .orderId(command.getOrderId())
                        .amount(command.getAmount())
                        .status("COMPLETED")
                        .build();

        repository.save(payment);

        System.out.println(
                "Payment processed successfully"
        );
    }
}