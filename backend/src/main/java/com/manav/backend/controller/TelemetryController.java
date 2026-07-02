package com.manav.backend.controller;

import com.manav.backend.model.Telemetry;
import com.manav.backend.service.TelemetryService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class TelemetryController {

    private final TelemetryService telemetryService;

    public TelemetryController(TelemetryService telemetryService) {
        this.telemetryService = telemetryService;
    }

    @GetMapping("/api/telemetry")
    public Map<String, Telemetry> getTelemetry() {
        return telemetryService.getLatestTelemetry();
    }
}