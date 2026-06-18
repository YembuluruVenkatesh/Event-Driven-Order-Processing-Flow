package com.example.inventory.service;

import com.example.common.dto.OrderEvent;
import com.example.inventory.entity.Inventory;
import com.example.inventory.repository.InventoryRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InventoryService {

    private final InventoryRepository repository;

    public void reduceStock(OrderEvent event) {

        try{
            System.out.println("event: "+event);
        Inventory inventory =
                repository.findById(
                        event.getProduct()
                ).orElse(
                        Inventory.builder()
                                .product(
                                        event.getProduct())
                                .stock(100)
                                .build()
                );

        if (inventory.getStock()
                < event.getQuantity()) {

            throw new RuntimeException(
                    "Insufficient stock");
        }

        inventory.setStock(
                inventory.getStock()
                        - event.getQuantity()
        );

        repository.save(inventory);

        System.out.println(
                "Inventory updated for "
                        + event.getProduct()
        );
        } catch (Exception e) {

            System.err.println(
                    "reduceStock inventory : Error processing event: "
                            + event
            );

            e.printStackTrace();

            // Re-throw so Retry/DLT still works
            throw e;
        }
    }
}