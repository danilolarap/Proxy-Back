package com.ucc.proxy.monitoring.proxy;

import com.ucc.proxy.monitoring.model.LogEntry;
import com.ucc.proxy.monitoring.service.MetricsService;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.UUID;

// Intermediario de ejecución
public class LoggingProxy<T> implements MicroserviceProxy<T> {
    private final MicroserviceProxy<T> targetService;
    private final String serviceId;
    private final MetricsService metricsService;

    public LoggingProxy(MicroserviceProxy<T> targetService, String serviceId, MetricsService metricsService) {
        this.targetService = targetService;
        this.serviceId = serviceId;
        this.metricsService = metricsService;
    }

    @Override
    public T execute(String operation, Object... params) {
        String requestId = UUID.randomUUID().toString();
        LocalDateTime startTime = LocalDateTime.now();
        long startMs = System.currentTimeMillis();
        
        // Creamos el log manualmente sin Builder
        LogEntry log = new LogEntry();
        log.setRequestId(requestId);
        log.setServiceId(serviceId);
        log.setOperation(operation);
        log.setTimestamp(startTime);
        log.setInputParams(Arrays.toString(params));

        try {
            // Call real object
            T result = targetService.execute(operation, params);
            
            long duration = System.currentTimeMillis() - startMs;
            
            // Log success status
            log.setDurationMs(duration);
            log.setStatus("SUCCESS");
            log.setResult(result != null ? result.toString() : "null");
            
            metricsService.addLog(log);
            return result;

        } catch (Exception e) {
            long duration = System.currentTimeMillis() - startMs;
            
            // Log error details
            log.setDurationMs(duration);
            log.setStatus("ERROR");
            log.setErrorMessage(e.getMessage());
            log.setStackTrace(getSummarizedStackTrace(e));
            
            metricsService.addLog(log);
            throw e; 
        }
    }

    private String getSummarizedStackTrace(Exception e) {
        StringWriter sw = new StringWriter();
        PrintWriter pw = new PrintWriter(sw);
        e.printStackTrace(pw);
        String fullStackTrace = sw.toString();
        // Limit to 5 lines
        return fullStackTrace.lines().limit(5).reduce("", (a, b) -> a + b + "\n");
    }
}
