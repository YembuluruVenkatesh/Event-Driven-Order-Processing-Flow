package com.example.notification.consumer;

import com.example.common.dto.OrderEvent;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DltConsumer {

    private final ObjectMapper mapper;

    @KafkaListener(
            topics = "orders-dlt",
            groupId = "notification-dlt-group"
    )
    public void consume(OrderEvent event)
            throws Exception {

        System.out.println("===== DLT EVENT RECEIVED =====");
        System.out.println(event);
    }
}