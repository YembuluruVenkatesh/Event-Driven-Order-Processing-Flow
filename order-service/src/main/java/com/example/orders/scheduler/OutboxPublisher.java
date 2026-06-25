package com.example.orders.scheduler;

import com.example.common.dto.OrderCreatedEvent;
import com.example.orders.dto.OutboxEvent;
import com.example.orders.producer.OrderProducer;
import com.example.orders.repository.OutboxRepository;
import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.RequiredArgsConstructor;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class OutboxPublisher {

    private final OutboxRepository repository;
    private final OrderProducer producer;
    private final ObjectMapper mapper;

    @Scheduled(fixedDelay = 5000)
    public void publish() throws Exception {

        List<OutboxEvent> events = repository.findByPublishedFalse();

        System.out.println("events : " + events);

        for (OutboxEvent e : events) {

            OrderCreatedEvent event =
                    mapper.readValue(
                            e.getPayload(),
                            OrderCreatedEvent.class
                    );

            System.out.println("Publishing payload: " + event);
            producer.publish(event);
            e.setPublished(true);
            repository.save(e);
            System.out.println("Published: " + e.getId());
        }
    }
}