package com.luchotxrres.monitor.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BatchExecution {
    private String batchId;
    private Instant startTime;
    private Instant endTime;
    private long durationMs;
}


