package com.example.notification.service;

import com.example.common.dto.OrderCreatedEvent;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    public void sendEmail(OrderCreatedEvent event) {

        System.out.println(
                "EMAIL SENT for order: "
                        + event.getOrderId()
        );
    }
}