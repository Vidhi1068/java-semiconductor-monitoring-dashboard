package com.semiconductor.monitoring_backend.service;

import com.semiconductor.monitoring_backend.entity.Telemetry;
import com.semiconductor.monitoring_backend.repository.TelemetryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TelemetryService {

    @Autowired
    private TelemetryRepository telemetryRepository;

    public List<Telemetry> getAllTelemetry() {
        return telemetryRepository.findAll();
    }

    public Telemetry getTelemetryById(Long id) {
        return telemetryRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Telemetry not found with id: " + id));
    }

    public Telemetry createTelemetry(Telemetry telemetry) {
        return telemetryRepository.save(telemetry);
    }

    public void deleteTelemetry(Long id) {
        Telemetry telemetry = getTelemetryById(id);
        telemetryRepository.delete(telemetry);
    }
}