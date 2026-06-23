package com.example.orders.consumer;

import com.example.common.dto.InventoryFailedEvent;
import com.example.common.dto.InventoryReservedEvent;
import com.example.orders.entity.Order;
import com.example.orders.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class InventoryEventConsumer_Old {

    /*private final OrderRepository repository;

    @KafkaListener(
            topics = "inventory-reserved",
            groupId = "order-group"
    )
    public void inventoryReserved(
            InventoryReservedEvent event) {

        Order order =
                repository.findById(
                                event.getOrderId())
                        .orElseThrow();

        order.setStatus("CONFIRMED");

        repository.save(order);

        System.out.println(
                "Order Confirmed"
        );
    }

    @KafkaListener(
            topics = "inventory-failed",
            groupId = "order-group"
    )
    public void inventoryFailed(
            InventoryFailedEvent event) {

        Order order =
                repository.findById(
                                event.getOrderId())
                        .orElseThrow();

        order.setStatus("CANCELLED");

        repository.save(order);

        System.out.println(
                "Order Cancelled"
        );
    }*/
}