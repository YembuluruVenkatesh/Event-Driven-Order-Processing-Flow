package com.example.common.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class InventoryReservedEvent {
        private String eventId;
        private String orderId;
        private String product;
        private Integer quantity;
}
