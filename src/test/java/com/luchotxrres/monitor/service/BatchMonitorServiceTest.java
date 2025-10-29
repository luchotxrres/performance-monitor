package com.luchotxrres.monitor.service;

import com.luchotxrres.monitor.model.BatchExecution;
import com.luchotxrres.monitor.model.MetricsSummary;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class BatchMonitorServiceTest {

    @Test
    void calculateMetrics_shouldComputeAverageMinMaxAndPercentiles() {
        BatchMonitorService service = new BatchMonitorService();

        List<BatchExecution> executions = List.of(
                BatchExecution.builder().batchId("a").durationMs(10).build(),
                BatchExecution.builder().batchId("b").durationMs(20).build(),
                BatchExecution.builder().batchId("c").durationMs(30).build(),
                BatchExecution.builder().batchId("d").durationMs(40).build(),
                BatchExecution.builder().batchId("e").durationMs(50).build(),
                BatchExecution.builder().batchId("f").durationMs(60).build(),
                BatchExecution.builder().batchId("g").durationMs(70).build(),
                BatchExecution.builder().batchId("h").durationMs(80).build(),
                BatchExecution.builder().batchId("i").durationMs(90).build(),
                BatchExecution.builder().batchId("j").durationMs(100).build()
        );

        MetricsSummary summary = service.calculateMetrics(executions);

        assertThat(summary.getCount()).isEqualTo(10);
        assertThat(summary.getMinMs()).isEqualTo(10);
        assertThat(summary.getMaxMs()).isEqualTo(100);
        assertThat(summary.getAverageMs()).isEqualTo(55.0);
        assertThat(summary.getP95Ms()).isEqualTo(100);
        assertThat(summary.getP99Ms()).isEqualTo(100);
    }
}


