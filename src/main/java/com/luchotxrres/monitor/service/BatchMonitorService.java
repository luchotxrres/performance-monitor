package com.luchotxrres.monitor.service;

import com.luchotxrres.monitor.model.BatchExecution;
import com.luchotxrres.monitor.model.MetricsSummary;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

@Service
public class BatchMonitorService {

    public List<BatchExecution> loadFromCsv(String classpathResource) {
        Resource resource = new ClassPathResource(classpathResource);
        List<BatchExecution> entries = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(resource.getInputStream(), StandardCharsets.UTF_8))) {
            String header = reader.readLine();
            if (header == null) {
                return entries;
            }
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.isBlank()) continue;
                String[] parts = line.split(",");
                if (parts.length < 4) continue;
                String batchId = parts[0].trim();
                Instant start = parseInstant(parts[1].trim());
                Instant end = parseInstant(parts[2].trim());
                long durationMs = parseLongOrDefault(parts[3].trim(), -1L);
                if (durationMs < 0 && start != null && end != null) {
                    durationMs = Math.max(0, end.toEpochMilli() - start.toEpochMilli());
                }
                if (batchId.isEmpty() || durationMs < 0) continue;
                entries.add(BatchExecution.builder()
                        .batchId(batchId)
                        .startTime(start)
                        .endTime(end)
                        .durationMs(durationMs)
                        .build());
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to read CSV: " + classpathResource, e);
        }
        return entries;
    }

    public MetricsSummary calculateMetrics(List<BatchExecution> executions) {
        Objects.requireNonNull(executions, "executions must not be null");
        if (executions.isEmpty()) {
            return MetricsSummary.builder()
                    .count(0)
                    .averageMs(0)
                    .minMs(0)
                    .maxMs(0)
                    .p95Ms(0)
                    .p99Ms(0)
                    .build();
        }

        List<Long> durations = executions.stream().map(BatchExecution::getDurationMs).sorted().toList();
        long count = durations.size();
        long min = durations.getFirst();
        long max = durations.getLast();
        double average = durations.stream().mapToLong(Long::longValue).average().orElse(0);
        long p95 = percentile(durations, 0.95);
        long p99 = percentile(durations, 0.99);

        return MetricsSummary.builder()
                .count(count)
                .averageMs(average)
                .minMs(min)
                .maxMs(max)
                .p95Ms(p95)
                .p99Ms(p99)
                .build();
    }

    private long percentile(List<Long> sortedDurations, double percentile) {
        int n = sortedDurations.size();
        if (n == 0) return 0;
        int index = (int) Math.ceil(percentile * n) - 1; // 0-based
        index = Math.min(Math.max(index, 0), n - 1);
        return sortedDurations.get(index);
    }

    private Instant parseInstant(String text) {
        if (text == null || text.isBlank()) return null;
        try {
            return Instant.parse(text);
        } catch (Exception e) {
            return null;
        }
    }

    private long parseLongOrDefault(String text, long defaultVal) {
        try {
            return Long.parseLong(text);
        } catch (Exception e) {
            return defaultVal;
        }
    }
}


