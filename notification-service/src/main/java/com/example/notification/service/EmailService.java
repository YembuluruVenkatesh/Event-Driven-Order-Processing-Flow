package com.example.notification.service;

import com.example.common.dto.OrderEvent;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    public void sendEmail(OrderEvent event) {

        System.out.println(
                "EMAIL SENT for order: "
                        + event.getOrderId()
        );
    }
}