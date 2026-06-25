package com.example.saga.consumer;

import com.example.common.dto.InventoryReservedEvent;
import com.example.common.dto.OrderCreatedEvent;
import com.example.common.dto.ProcessPaymentCommand;
import com.example.common.dto.ReserveInventoryCommand;
import com.example.saga.entity.SagaState;
import com.example.saga.producer.SagaProducer;
import com.example.saga.repository.SagaStateRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class SagaConsumer {

    private final SagaStateRepository repository;
    private final SagaProducer producer;

    @KafkaListener(
            topics = "order-created",
            groupId = "saga-group"
    )
    public void consume(OrderCreatedEvent event) {

        System.out.println("Saga received OrderCreatedEvent");
        System.out.println(event);

        String sagaId = UUID.randomUUID().toString();

        repository.save(
                new SagaState(
                        sagaId,
                        event.getOrderId(),
                        "STARTED"
                )
        );

        producer.sendReserveInventory(
                new ReserveInventoryCommand(
                        sagaId,
                        event.getOrderId(),
                        event.getProduct(),
                        event.getQuantity()
                )
        );

        System.out.println(
                "Saga started: " + sagaId
        );
    }

    @KafkaListener(
            topics = "inventory-reserved",
            groupId = "saga-group"
    )
    public void inventoryReserved(
            InventoryReservedEvent event) {

        System.out.println(
                "Saga received InventoryReservedEvent"
        );

        System.out.println(event);

        SagaState saga =
                repository.findById(
                        event.getSagaId()
                ).orElseThrow();

        saga.setStatus(
                "INVENTORY_RESERVED"
        );

        repository.save(saga);

        producer.sendProcessPayment(
                new ProcessPaymentCommand(
                        event.getSagaId(),
                        event.getOrderId(),
                        1000.0
                )
        );

        System.out.println(
                "Payment processing started"
        );
    }
}