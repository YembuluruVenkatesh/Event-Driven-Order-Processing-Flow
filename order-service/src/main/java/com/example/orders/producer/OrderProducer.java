package com.example.orders.producer;

import com.example.orders.dto.OrderEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderProducer {

    private final KafkaTemplate<String, OrderEvent>
            kafkaTemplate;

    public void publish(OrderEvent event) {

        kafkaTemplate.send(
                "orders",event);
    }
}