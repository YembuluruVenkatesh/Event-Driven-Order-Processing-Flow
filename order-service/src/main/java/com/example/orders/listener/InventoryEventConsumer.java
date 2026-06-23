package com.example.orders.listener;

import com.example.common.dto.InventoryFailedEvent;
import com.example.common.dto.InventoryReservedEvent;
import com.example.orders.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class InventoryEventConsumer {

    private final OrderRepository repository;

    @KafkaListener(
            topics = "inventory-failed",
            groupId = "order-group"
    )
    public void failed(
            InventoryFailedEvent event) {
        System.out.println("failed: "+event);
    }
    @KafkaListener(
            topics = "inventory-reserved",
            groupId = "order-group"
    )
    public void reserved(
            InventoryReservedEvent event) {
        System.out.println("reserved: "+event);
    }
}