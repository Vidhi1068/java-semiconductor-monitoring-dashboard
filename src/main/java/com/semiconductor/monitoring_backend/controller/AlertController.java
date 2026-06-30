package com.semiconductor.monitoring_backend.controller;

import com.semiconductor.monitoring_backend.entity.Alert;
import com.semiconductor.monitoring_backend.service.AlertService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/alerts")
public class AlertController {

    @Autowired
    private AlertService alertService;

    // Get all alerts
    @GetMapping
    public List<Alert> getAllAlerts() {
        return alertService.getAllAlerts();
    }

    // Get alert by ID
    @GetMapping("/{id}")
    public ResponseEntity<Alert> getAlertById(@PathVariable Long id) {
        return ResponseEntity.ok(
                alertService.getAlertById(id)
        );
    }

    // Create a new alert
    @PostMapping
    public ResponseEntity<Alert> createAlert(@RequestBody Alert alert) {
        return ResponseEntity.ok(
                alertService.createAlert(alert)
        );
    }

    // Update an existing alert
    @PutMapping("/{id}")
    public ResponseEntity<Alert> updateAlert(
            @PathVariable Long id,
            @RequestBody Alert alert) {

        return ResponseEntity.ok(
                alertService.updateAlert(id, alert)
        );
    }

    // Delete an alert
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteAlert(@PathVariable Long id) {

        alertService.deleteAlert(id);

        return ResponseEntity.ok("Alert deleted successfully");
    }
}