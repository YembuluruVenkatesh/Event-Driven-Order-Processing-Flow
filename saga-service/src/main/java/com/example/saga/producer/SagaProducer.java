package com.example.saga.producer;

import com.example.common.dto.ProcessPaymentCommand;
import com.example.common.dto.ReserveInventoryCommand;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class SagaProducer {

    private final KafkaTemplate<String,Object> kafkaTemplate;

    public void sendReserveInventory(
            ReserveInventoryCommand command) {

        kafkaTemplate.send(
                "reserve-inventory",
                command.getOrderId(),
                command
        );

        System.out.println(
                "ReserveInventoryCommand Published"
        );
    }

    public void sendProcessPayment(
            ProcessPaymentCommand command) {

        kafkaTemplate.send(
                "process-payment",
                command.getOrderId(),
                command
        );

        System.out.println(
                "ProcessPaymentCommand Published"
        );
    }
}