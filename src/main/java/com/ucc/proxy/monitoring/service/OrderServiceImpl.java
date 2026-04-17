package com.ucc.proxy.monitoring.service;

import com.ucc.proxy.monitoring.proxy.MicroserviceProxy;
import org.springframework.stereotype.Service;
import java.util.Random;
import java.util.UUID;

@Service
public class OrderServiceImpl implements MicroserviceProxy<Object> {
    private final Random random = new Random();

    @Override
    public Object execute(String operation, Object... params) {
        simulateDelay(100, 300);

        return switch (operation.toLowerCase()) {
            case "createorder" -> "Order #" + UUID.randomUUID().toString().substring(0, 8).toUpperCase() + " created for customer: " + params[0];
            case "getorderstatus" -> "Status of order #" + params[0] + ": PROCESSING";
            default -> throw new IllegalArgumentException("Operation not supported by OrderService: " + operation);
        };
    }

    private void simulateDelay(int min, int max) {
        try { Thread.sleep(random.nextInt(max - min) + min); } catch (InterruptedException ignored) {}
    }
}
