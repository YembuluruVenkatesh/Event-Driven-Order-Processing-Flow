package com.example.payment.producer;

import com.example.common.dto.PaymentCompletedEvent;
import com.example.common.dto.PaymentFailedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PaymentProducer {

    private final KafkaTemplate<String,Object> kafkaTemplate;

    public void publishSuccess(
            PaymentCompletedEvent event) {

        kafkaTemplate.send(
                "payment-completed",
                event.getOrderId(),
                event
        );

        System.out.println(
                "PaymentCompletedEvent Published"
        );
    }

    public void publishFailure(
            PaymentFailedEvent event) {

        kafkaTemplate.send(
                "payment-failed",
                event.getOrderId(),
                event
        );

        System.out.println(
                "PaymentFailedEvent Published"
        );
    }
}