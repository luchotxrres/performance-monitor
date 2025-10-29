package com.luchotxrres.monitor.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MetricsSummary {
    private long count;
    private double averageMs;
    private long minMs;
    private long maxMs;
    private long p95Ms;
    private long p99Ms;
}


