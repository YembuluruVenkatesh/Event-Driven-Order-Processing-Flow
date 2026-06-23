package com.example.inventory.consumer;

import com.example.common.dto.InventoryFailedEvent;
import com.example.common.dto.InventoryReservedEvent;
import com.example.common.dto.OrderEvent;
import com.example.inventory.entity.ProcessedEvent;
import com.example.inventory.producer.InventoryEventProducer;
import com.example.inventory.producer.InventoryProducer;
import com.example.inventory.repository.ProcessedEventRepository;
import com.example.inventory.service.InventoryService;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class InventoryConsumer {

    private final InventoryService inventoryService;
    private final ProcessedEventRepository repository;
    private final InventoryProducer producer;

    @KafkaListener(
            topics = "orders",
            groupId = "inventory-group"
    )
    @Transactional
    public void consume(OrderEvent event) {

        try {

            System.out.println("STEP 1: Event received");
            System.out.println(event);

            System.out.println("STEP 2: Checking duplicate");

            if (repository.existsById(
                    event.getEventId())) {

                System.out.println(
                        "Duplicate event ignored");

                return;
            }

            System.out.println(
                    "STEP 3: Calling reduceStock");

            inventoryService.reduceStock(event);
            producer.publishReserved(
                    new InventoryReservedEvent(
                            UUID.randomUUID().toString(),
                            event.getOrderId(),
                            event.getProduct(),
                            event.getQuantity()
                    )
            );
            System.out.println(
                    "STEP 4: Saving ProcessedEvent");

            repository.save(
                    new ProcessedEvent(
                            event.getEventId(),
                            LocalDateTime.now()
                    )
            );

            System.out.println(
                    "STEP 5: SUCCESS");

        } catch (Exception e) {

            System.err.println("ERROR OCCURRED");

            producer.publishFailed(
                    new InventoryFailedEvent(
                            UUID.randomUUID().toString(),
                            event.getOrderId(),
                            e.getMessage()
                    )
            );
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }
}