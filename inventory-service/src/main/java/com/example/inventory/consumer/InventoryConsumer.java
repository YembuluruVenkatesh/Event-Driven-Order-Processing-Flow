package com.example.inventory.consumer;

import com.example.common.dto.OrderEvent;
import com.example.inventory.entity.ProcessedEvent;
import com.example.inventory.repository.ProcessedEventRepository;
import com.example.inventory.service.InventoryService;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class InventoryConsumer {

    private final InventoryService inventoryService;
    private final ProcessedEventRepository repository;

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

            System.err.println(
                    "ERROR OCCURRED");

            e.printStackTrace();

            throw new RuntimeException(e);
        }
    }
}