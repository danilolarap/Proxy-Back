package com.ucc.proxy.monitoring.model;

import java.time.LocalDateTime;

public class LogEntry {
    private String requestId;
    private String serviceId;
    private String operation;
    private Long durationMs;
    private String status;
    private LocalDateTime timestamp;
    private String inputParams;
    private String result;
    private String errorMessage;
    private String stackTrace;

    // Constructor vacío
    public LogEntry() {}

    // Constructor completo para facilitar el uso
    public LogEntry(String requestId, String serviceId, String operation, Long durationMs, String status, 
                    LocalDateTime timestamp, String inputParams, String result, String errorMessage, String stackTrace) {
        this.requestId = requestId;
        this.serviceId = serviceId;
        this.operation = operation;
        this.durationMs = durationMs;
        this.status = status;
        this.timestamp = timestamp;
        this.inputParams = inputParams;
        this.result = result;
        this.errorMessage = errorMessage;
        this.stackTrace = stackTrace;
    }

    // Getters y Setters manuales (Sin depender de Lombok)
    public String getRequestId() { return requestId; }
    public void setRequestId(String requestId) { this.requestId = requestId; }

    public String getServiceId() { return serviceId; }
    public void setServiceId(String serviceId) { this.serviceId = serviceId; }

    public String getOperation() { return operation; }
    public void setOperation(String operation) { this.operation = operation; }

    public Long getDurationMs() { return durationMs; }
    public void setDurationMs(Long durationMs) { this.durationMs = durationMs; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }

    public String getInputParams() { return inputParams; }
    public void setInputParams(String inputParams) { this.inputParams = inputParams; }

    public String getResult() { return result; }
    public void setResult(String result) { this.result = result; }

    public String getErrorMessage() { return errorMessage; }
    public void setErrorMessage(String errorMessage) { this.errorMessage = errorMessage; }

    public String getStackTrace() { return stackTrace; }
    public void setStackTrace(String stackTrace) { this.stackTrace = stackTrace; }
}
