package com.example.notification.consumer;

import com.example.common.dto.OrderEvent;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class DltConsumer {

    @KafkaListener(
            topics = "orders-dlt",
            groupId = "inventory-dlt-group"
    )
    public void consume(OrderEvent event) {

        System.out.println("===== DLT =====");
        System.out.println(event);
        System.out.println("================");
    }
}