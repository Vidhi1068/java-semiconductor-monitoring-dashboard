package com.semiconductor.monitoring_backend.service;

import com.semiconductor.monitoring_backend.entity.*;
import com.semiconductor.monitoring_backend.repository.AlertRepository;
import com.semiconductor.monitoring_backend.repository.DeviceRepository;
import com.semiconductor.monitoring_backend.repository.TelemetryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Random;

@Service
public class SensorSimulationService {

    @Autowired
    private DeviceRepository deviceRepository;

    @Autowired
    private TelemetryRepository telemetryRepository;

    @Autowired
    private AlertRepository alertRepository;

    private final Random random = new Random();

    @Scheduled(fixedRate = 5000)
    public void generateTelemetry() {

        List<Device> devices = deviceRepository.findAll();

        if (devices.isEmpty()) {
            return;
        }

        Device device = devices.get(
                random.nextInt(devices.size())
        );

        System.out.println("Selected Device ID : " + device.getId());
System.out.println("Selected Device Name : " + device.getName());

        double temperature = 40 + random.nextDouble() * 60;

        double voltage = 2.5 + random.nextDouble() * 2;

         Telemetry telemetry = new Telemetry();

        telemetry.setDevice(device);

        telemetry.setTemperature(temperature);

        telemetry.setVoltage(voltage);

        telemetryRepository.save(telemetry);

        System.out.println("--------------------------------");
        System.out.println("Telemetry Generated");
        System.out.println("Device : " + device.getName());
        System.out.println("Temperature : " + temperature);
        System.out.println("Voltage : " + voltage);

        // Check temperature
if (temperature > 85) {

    Alert alert = new Alert();

    alert.setDevice(device);

    alert.setAlertType("HIGH TEMPERATURE");

    alert.setMessage("Temperature exceeded safe limit.");

    alert.setSeverity(Severity.HIGH);

    alert.setResolved(false);

    alertRepository.save(alert);

    System.out.println("🔥 HIGH TEMPERATURE ALERT CREATED");
}

// Check voltage
if (voltage < 2.8) {

    Alert alert = new Alert();

    alert.setDevice(device);

    alert.setAlertType("LOW VOLTAGE");

    alert.setMessage("Voltage dropped below safe limit.");

    alert.setSeverity(Severity.CRITICAL);

    alert.setResolved(false);

    alertRepository.save(alert);

    System.out.println("⚡ LOW VOLTAGE ALERT CREATED");
}

    }
}