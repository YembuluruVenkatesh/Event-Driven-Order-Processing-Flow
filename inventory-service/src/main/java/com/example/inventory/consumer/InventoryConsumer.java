package com.example.inventory.consumer;

import com.example.common.dto.InventoryFailedEvent;
import com.example.common.dto.InventoryReservedEvent;
import com.example.common.dto.ReserveInventoryCommand;
import com.example.inventory.entity.ProcessedEvent;
import com.example.inventory.producer.InventoryProducer;
import com.example.inventory.repository.ProcessedEventRepository;
import com.example.inventory.service.InventoryService;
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
    private final InventoryProducer producer;

    @KafkaListener(
            topics = "reserve-inventory",
            groupId = "inventory-group"
    )
    @Transactional
    public void consume(
            ReserveInventoryCommand command) {

        try {

            System.out.println("STEP 1: Command received");
            System.out.println(command);

            String eventId =
                    command.getSagaId();

            System.out.println(
                    "STEP 2: Checking duplicate");

            if (repository.existsById(eventId)) {

                System.out.println(
                        "Duplicate command ignored");

                return;
            }

            System.out.println(
                    "STEP 3: Calling reduceStock");

            inventoryService.reduceStock(command);

            System.out.println(
                    "STEP 4: Publishing InventoryReservedEvent");

            producer.publishReserved(
                    new InventoryReservedEvent(
                            command.getSagaId(),
                            command.getOrderId(),
                            command.getProduct(),
                            command.getQuantity()
                    )
            );

            System.out.println(
                    "STEP 5: Saving ProcessedEvent");

            repository.save(
                    new ProcessedEvent(
                            eventId,
                            LocalDateTime.now()
                    )
            );

            System.out.println(
                    "STEP 6: SUCCESS");

        } catch (Exception e) {

            System.err.println(
                    "ERROR OCCURRED");

            producer.publishFailed(
                    new InventoryFailedEvent(
                            command.getSagaId(),
                            command.getOrderId(),
                            e.getMessage()
                    )
            );

            e.printStackTrace();

            throw new RuntimeException(e);
        }
    }
}