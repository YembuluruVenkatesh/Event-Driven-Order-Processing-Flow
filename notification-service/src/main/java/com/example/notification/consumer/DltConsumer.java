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
            groupId = "inventory-dlt-group"
    )
    public void consume(String message)
            throws Exception {

        System.out.println("===== DLT EVENT RECEIVED =====");

        OrderEvent event =
                mapper.readValue(
                        message,
                        OrderEvent.class
                );

        System.out.println(event);
    }
}