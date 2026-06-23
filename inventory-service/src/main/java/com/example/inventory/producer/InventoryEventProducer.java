package com.example.inventory.producer;

import com.example.common.dto.InventoryFailedEvent;
import com.example.common.dto.InventoryReservedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class InventoryEventProducer {

    /*private final KafkaTemplate<String,Object> kafkaTemplate;

    public void publishReserved(
            InventoryReservedEvent event) {

        kafkaTemplate.send(
                "inventory-events",
                event
        );
        System.out.println("InventoryEventProducer publishReserved");
    }

    public void publishFailed(
            InventoryFailedEvent event) {

        kafkaTemplate.send(
                "inventory-events",
                event
        );
        System.out.println("InventoryEventProducer publishFailed");
    }*/
}
