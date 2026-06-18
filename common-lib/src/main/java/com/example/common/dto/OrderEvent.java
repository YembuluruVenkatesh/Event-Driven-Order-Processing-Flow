package com.example.common.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderEvent implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private String eventId;

    private String orderId;

    private String product;

    private Integer quantity;

    private String status;

    private LocalDateTime createdAt;
}