package com.ucc.proxy.monitoring.config;

import com.ucc.proxy.monitoring.proxy.LoggingProxy;
import com.ucc.proxy.monitoring.proxy.MicroserviceProxy;
import com.ucc.proxy.monitoring.service.InventoryServiceImpl;
import com.ucc.proxy.monitoring.service.MetricsService;
import com.ucc.proxy.monitoring.service.OrderServiceImpl;
import com.ucc.proxy.monitoring.service.PaymentServiceImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// Inyección de dependencias
@Configuration
public class ProxyConfig {

    @Bean(name = "inventoryProxy")
    public MicroserviceProxy<Object> inventoryProxy(InventoryServiceImpl service, MetricsService metricsService) {
        return new LoggingProxy<>(service, "inventory", metricsService);
    }

    @Bean(name = "orderProxy")
    public MicroserviceProxy<Object> orderProxy(OrderServiceImpl service, MetricsService metricsService) {
        return new LoggingProxy<>(service, "orders", metricsService);
    }

    @Bean(name = "paymentProxy")
    public MicroserviceProxy<Object> paymentProxy(PaymentServiceImpl service, MetricsService metricsService) {
        return new LoggingProxy<>(service, "payments", metricsService);
    }
}
