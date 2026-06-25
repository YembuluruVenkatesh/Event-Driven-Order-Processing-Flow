package com.example.inventory.service;

import com.example.common.dto.ReserveInventoryCommand;
import com.example.inventory.entity.Inventory;
import com.example.inventory.repository.InventoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InventoryService {

    private final InventoryRepository repository;

    public void reduceStock(
            ReserveInventoryCommand command) {

        try {

            System.out.println(
                    "command: " + command);

            Inventory inventory =
                    repository.findById(
                            command.getProduct()
                    ).orElse(
                            Inventory.builder()
                                    .product(
                                            command.getProduct())
                                    .stock(100)
                                    .build()
                    );

            if (inventory.getStock()
                    < command.getQuantity()) {

                throw new RuntimeException(
                        "Insufficient stock");
            }

            inventory.setStock(
                    inventory.getStock()
                            - command.getQuantity()
            );

            repository.save(inventory);

            System.out.println(
                    "Inventory updated for "
                            + command.getProduct()
            );

        } catch (Exception e) {

            System.err.println(
                    "reduceStock inventory : Error processing command: "
                            + command
            );

            e.printStackTrace();

            throw e;
        }
    }
}