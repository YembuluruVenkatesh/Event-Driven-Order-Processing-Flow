package com.example.payment.consumer;

import com.example.common.dto.PaymentCompletedEvent;
import com.example.common.dto.ProcessPaymentCommand;
import com.example.payment.producer.PaymentProducer;
import com.example.payment.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PaymentConsumer {

    private final PaymentService paymentService;
    private final PaymentProducer producer;

    @KafkaListener(
            topics = "process-payment",
            groupId = "payment-group"
    )
    public void consume(
            ProcessPaymentCommand command) {

        System.out.println(
                "ProcessPaymentCommand received"
        );

        paymentService.processPayment(command);

        producer.publishSuccess(
                new PaymentCompletedEvent(
                        command.getSagaId(),
                        command.getOrderId(),
                        command.getAmount()
                )
        );
    }
}