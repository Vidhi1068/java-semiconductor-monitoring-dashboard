package com.semiconductor.monitoring_backend.repository;

import com.semiconductor.monitoring_backend.entity.Telemetry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TelemetryRepository
        extends JpaRepository<Telemetry, Long> {
}