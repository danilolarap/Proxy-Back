package com.ucc.proxy.monitoring.controller;

import com.ucc.proxy.monitoring.model.LogEntry;
import com.ucc.proxy.monitoring.proxy.MicroserviceProxy;
import com.ucc.proxy.monitoring.service.MetricsService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Random;

@RestController
@RequestMapping("/api/metrics")
@CrossOrigin(origins = "*")
public class MetricsController {

    private final MetricsService metricsService;
    private final MicroserviceProxy<Object> inventoryProxy;
    private final MicroserviceProxy<Object> orderProxy;
    private final MicroserviceProxy<Object> paymentProxy;

    public MetricsController(
            MetricsService metricsService,
            @Qualifier("inventoryProxy") MicroserviceProxy<Object> inventoryProxy,
            @Qualifier("orderProxy") MicroserviceProxy<Object> orderProxy,
            @Qualifier("paymentProxy") MicroserviceProxy<Object> paymentProxy) {
        this.metricsService = metricsService;
        this.inventoryProxy = inventoryProxy;
        this.orderProxy = orderProxy;
        this.paymentProxy = paymentProxy;
    }

    @GetMapping("/summary")
    public Map<String, Object> getSummary() {
        return metricsService.getMetricsSummary();
    }

    @GetMapping("/logs")
    public List<LogEntry> getLogs(
            @RequestParam(required = false) String service,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime from,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime to) {
        return metricsService.getFilteredLogs(service, status, from, to);
    }

    @PostMapping("/simulate-load")
    public Map<String, String> simulateLoad() {
        Random random = new Random();
        String[] inventoryOps = {"getStock", "updateInventory"};
        String[] orderOps = {"createOrder", "getOrderStatus"};
        String[] paymentOps = {"processPayment", "refund"};

        new Thread(() -> {
            for (int i = 0; i < 50; i++) {
                int serviceChoice = random.nextInt(3);
                try {
                    switch (serviceChoice) {
                        case 0 -> inventoryProxy.execute(inventoryOps[random.nextInt(2)], "Simulated Item " + i);
                        case 1 -> orderProxy.execute(orderOps[random.nextInt(2)], "Simulated User " + i);
                        case 2 -> paymentProxy.execute(paymentOps[random.nextInt(2)], random.nextInt(1000));
                    }
                } catch (Exception ignored) {
                    // Ignore simulation errors
                }
                // Small delay between calls
                try { Thread.sleep(50); } catch (InterruptedException ignored) {}
            }
        }).start();

        return Map.of("message", "Simulation of 50 calls started in background.");
    }
}
