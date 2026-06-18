package com.example.orders.scheduler;

import com.example.orders.dto.OutboxEvent;
import com.example.orders.producer.OrderProducer;
import com.example.orders.repository.OutboxRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class OutboxPublisher {

    private final OutboxRepository repository;
    private final OrderProducer producer;

    @Scheduled(fixedDelay = 5000)
    public void publish() {

        List<OutboxEvent> events =
                repository.findByPublishedFalse();

        System.out.println("events : "+events);
        for (OutboxEvent e : events) {

            System.out.println(
                    "Publishing payload: "
                            + e.getPayload()
            );
            producer.publish(e.getPayload());

            e.setPublished(true);

            repository.save(e);

            System.out.println(
                    "Published: " + e.getId()
            );
        }
    }
}