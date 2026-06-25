package com.example.inventory.consumer;

import com.example.common.dto.OrderCreatedEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class DltConsumer {

    @KafkaListener(
            topics = "orders-dlt",
            groupId = "inventory-dlt-group"
    )
    public void consume(OrderCreatedEvent event) {

        System.out.println(
                "DLT Event received: "
                        + event
        );
    }
}