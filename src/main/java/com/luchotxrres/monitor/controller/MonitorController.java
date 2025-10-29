package com.luchotxrres.monitor.controller;

import com.luchotxrres.monitor.model.MetricsSummary;
import com.luchotxrres.monitor.service.BatchMonitorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/api/v1/monitor", produces = MediaType.APPLICATION_JSON_VALUE)
@RequiredArgsConstructor
public class MonitorController {

    private final BatchMonitorService batchMonitorService;

    @GetMapping("/summary")
    public MetricsSummary getSummary() {
        var executions = batchMonitorService.loadFromCsv("sample_data.csv");
        return batchMonitorService.calculateMetrics(executions);
    }
}


