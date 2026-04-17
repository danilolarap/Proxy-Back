package com.ucc.proxy.monitoring.service;

import com.ucc.proxy.monitoring.proxy.MicroserviceProxy;
import org.springframework.stereotype.Service;
import java.util.Random;

@Service
public class PaymentServiceImpl implements MicroserviceProxy<Object> {
    private final Random random = new Random();

    @Override
    public Object execute(String operation, Object... params) {
        simulateDelay(200, 500);

        // 10% intentional failure
        if (random.nextInt(100) < 10) {
            throw new RuntimeException("Payment gateway error: Insufficient funds or timeout.");
        }

        return switch (operation.toLowerCase()) {
            case "processpayment" -> "Payment of $" + params[0] + " processed successfully via card ending in 4567";
            case "refund" -> "Refund for amount $" + params[0] + " completed correctly.";
            default -> throw new IllegalArgumentException("Operation not supported by PaymentService: " + operation);
        };
    }

    private void simulateDelay(int min, int max) {
        try { Thread.sleep(random.nextInt(max - min) + min); } catch (InterruptedException ignored) {}
    }
}
