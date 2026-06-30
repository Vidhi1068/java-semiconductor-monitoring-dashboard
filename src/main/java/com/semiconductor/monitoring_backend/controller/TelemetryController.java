package com.semiconductor.monitoring_backend.controller;

import com.semiconductor.monitoring_backend.entity.Telemetry;
import com.semiconductor.monitoring_backend.service.TelemetryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/telemetry")
public class TelemetryController {

    @Autowired
    private TelemetryService telemetryService;

    @GetMapping
    public List<Telemetry> getAllTelemetry() {
        return telemetryService.getAllTelemetry();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Telemetry> getTelemetryById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                telemetryService.getTelemetryById(id));
    }

    @PostMapping
    public ResponseEntity<Telemetry> createTelemetry(
            @RequestBody Telemetry telemetry) {

        return ResponseEntity.ok(
                telemetryService.createTelemetry(telemetry));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteTelemetry(
            @PathVariable Long id) {

        telemetryService.deleteTelemetry(id);

        return ResponseEntity.ok(
                "Telemetry deleted successfully");
    }
}