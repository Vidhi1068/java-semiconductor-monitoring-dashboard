package com.semiconductor.monitoring_backend.service;

import com.semiconductor.monitoring_backend.dto.DashboardSummary;
import com.semiconductor.monitoring_backend.entity.DeviceStatus;
import com.semiconductor.monitoring_backend.entity.Severity;
import com.semiconductor.monitoring_backend.repository.AlertRepository;
import com.semiconductor.monitoring_backend.repository.DeviceRepository;
import com.semiconductor.monitoring_backend.repository.TelemetryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DashboardService {

    @Autowired
    private DeviceRepository deviceRepository;

    @Autowired
    private TelemetryRepository telemetryRepository;

    @Autowired
    private AlertRepository alertRepository;

    public DashboardSummary getDashboardSummary() {

        long totalDevices = deviceRepository.count();

        long activeDevices = deviceRepository.findAll()
                .stream()
                .filter(device -> device.getStatus() == DeviceStatus.ACTIVE)
                .count();

        long totalTelemetry = telemetryRepository.count();

        long totalAlerts = alertRepository.count();

        long criticalAlerts = alertRepository.findAll()
                .stream()
                .filter(alert -> alert.getSeverity() == Severity.CRITICAL)
                .count();

        return new DashboardSummary(
                totalDevices,
                activeDevices,
                totalTelemetry,
                totalAlerts,
                criticalAlerts
        );
    }
}