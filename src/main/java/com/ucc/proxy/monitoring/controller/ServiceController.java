package com.ucc.proxy.monitoring.controller;

import com.ucc.proxy.monitoring.proxy.MicroserviceProxy;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/services")
@CrossOrigin(origins = "*") // Allow frontend connections
public class ServiceController {

    private final MicroserviceProxy<Object> inventoryProxy;
    private final MicroserviceProxy<Object> orderProxy;
    private final MicroserviceProxy<Object> paymentProxy;

    public ServiceController(
            @Qualifier("inventoryProxy") MicroserviceProxy<Object> inventoryProxy,
            @Qualifier("orderProxy") MicroserviceProxy<Object> orderProxy,
            @Qualifier("paymentProxy") MicroserviceProxy<Object> paymentProxy) {
        this.inventoryProxy = inventoryProxy;
        this.orderProxy = orderProxy;
        this.paymentProxy = paymentProxy;
    }

    @PostMapping("/inventory/{operation}")
    public Object callInventory(@PathVariable String operation, @RequestBody(required = false) Map<String, Object> body) {
        Object param = (body != null && body.containsKey("param")) ? body.get("param") : "Default";
        return inventoryProxy.execute(operation, param);
    }

    @PostMapping("/orders/{operation}")
    public Object callOrders(@PathVariable String operation, @RequestBody(required = false) Map<String, Object> body) {
        Object param = (body != null && body.containsKey("param")) ? body.get("param") : "Default User";
        return orderProxy.execute(operation, param);
    }

    @PostMapping("/payments/{operation}")
    public Object callPayments(@PathVariable String operation, @RequestBody(required = false) Map<String, Object> body) {
        Object param = (body != null && body.containsKey("param")) ? body.get("param") : "0.0";
        return paymentProxy.execute(operation, param);
    }
}
