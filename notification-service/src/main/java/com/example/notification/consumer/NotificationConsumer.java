package com.example.notification.consumer;

import com.example.common.dto.OrderEvent;
import com.example.notification.entity.ProcessedEvent;
import com.example.notification.repository.ProcessedEventRepository;
import com.example.notification.service.EmailService;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class NotificationConsumer {

    private final ObjectMapper mapper;
    private final EmailService emailService;
    private final ProcessedEventRepository repository;

    @KafkaListener(
            topics = "orders",
            groupId = "notification-group"
    )
    @Transactional
    public void consume(String message) {

        try {

            OrderEvent event =
                    mapper.readValue(
                            message,
                            OrderEvent.class
                    );

            if (repository.existsById(
                    event.getEventId())) {

                System.out.println(
                        "Duplicate event ignored"
                );

                return;
            }

            emailService.sendEmail(event);

            repository.save(
                    new ProcessedEvent(
                            event.getEventId(),
                            LocalDateTime.now()
                    )
            );

            System.out.println(
                    "Notification processed: "
                            + event.getOrderId()
            );

        } catch (Exception e) {

            e.printStackTrace();

            throw new RuntimeException(e);
        }
    }
}