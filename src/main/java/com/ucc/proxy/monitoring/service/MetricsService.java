package com.ucc.proxy.monitoring.service;

import com.ucc.proxy.monitoring.model.LogEntry;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.stream.Collectors;

@Service
public class MetricsService {
    // Thread-safe list for logs
    private final List<LogEntry> logs = new CopyOnWriteArrayList<>();

    public void addLog(LogEntry log) {
        logs.add(log);
    }

    public List<LogEntry> getAllLogs() {
        List<LogEntry> sortedLogs = new ArrayList<>(logs);
        Collections.sort(sortedLogs, (a, b) -> b.getTimestamp().compareTo(a.getTimestamp()));
        return sortedLogs;
    }

    public List<LogEntry> getFilteredLogs(String service, String status, LocalDateTime from, LocalDateTime to) {
        return logs.stream()
                .filter(log -> service == null || log.getServiceId().equalsIgnoreCase(service))
                .filter(log -> status == null || log.getStatus().equalsIgnoreCase(status))
                .filter(log -> from == null || !log.getTimestamp().isBefore(from))
                .filter(log -> to == null || !log.getTimestamp().isAfter(to))
                .sorted((a, b) -> b.getTimestamp().compareTo(a.getTimestamp()))
                .collect(Collectors.toList());
    }

    public Map<String, Object> getMetricsSummary() {
        long totalCalls = logs.size();
        long errorCalls = logs.stream().filter(log -> "ERROR".equals(log.getStatus())).count();
        double globalErrorRate = totalCalls == 0 ? 0 : (double) errorCalls / totalCalls * 100;

        Map<String, Map<String, Object>> serviceMetrics = new HashMap<>();
        
        // Agrupamos por ServiceId
        Map<String, List<LogEntry>> groupedLogs = logs.stream()
                .collect(Collectors.groupingBy(log -> log.getServiceId()));

        for (Map.Entry<String, List<LogEntry>> entry : groupedLogs.entrySet()) {
            List<LogEntry> serviceLogs = entry.getValue();
            long count = serviceLogs.size();
            long errors = serviceLogs.stream().filter(log -> "ERROR".equals(log.getStatus())).count();
            double avgTime = serviceLogs.stream()
                    .mapToLong(log -> log.getDurationMs())
                    .average()
                    .orElse(0);
            
            Map<String, Object> stats = new HashMap<>();
            stats.put("totalCalls", count);
            stats.put("errorRate", count == 0 ? 0 : (double) errors / count * 100);
            stats.put("avgResponseTime", avgTime);
            
            serviceMetrics.put(entry.getKey(), stats);
        }

        Map<String, Object> summary = new HashMap<>();
        summary.put("totalCalls", totalCalls);
        summary.put("errorRate", globalErrorRate);
        summary.put("serviceMetrics", serviceMetrics);
        
        return summary;
    }
}
