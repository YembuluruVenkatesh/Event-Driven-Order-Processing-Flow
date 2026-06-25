package com.example.orders.producer;

import com.example.common.dto.OrderCreatedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class OrderProducer {

    private final KafkaTemplate<String,Object> kafkaTemplate;

    public void publish(
            OrderCreatedEvent event) {

        kafkaTemplate.send(
                "order-created",
                event.getOrderId(),
                event
        );

        System.out.println(
                "OrderCreatedEvent Published"
        );
    }
}