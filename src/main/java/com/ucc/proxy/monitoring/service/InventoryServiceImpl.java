package com.ucc.proxy.monitoring.service;

import com.ucc.proxy.monitoring.proxy.MicroserviceProxy;
import org.springframework.stereotype.Service;
import java.util.Random;

@Service
public class InventoryServiceImpl implements MicroserviceProxy<Object> {
    private final Random random = new Random();

    @Override
    public Object execute(String operation, Object... params) {
        // Simulate network delay
        simulateDelay(50, 150);

        return switch (operation.toLowerCase()) {
            case "getstock" -> "Available stock: " + (random.nextInt(100) + 1) + " units";
            case "updateinventory" -> "Inventory updated for product: " + params[0];
            default -> throw new IllegalArgumentException("Operation not supported by InventoryService: " + operation);
        };
    }

    private void simulateDelay(int min, int max) {
        try { Thread.sleep(random.nextInt(max - min) + min); } catch (InterruptedException ignored) {}
    }
}
