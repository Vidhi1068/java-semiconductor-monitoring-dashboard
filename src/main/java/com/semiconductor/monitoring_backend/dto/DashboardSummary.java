package com.semiconductor.monitoring_backend.dto;

public class DashboardSummary {

    private long totalDevices;
    private long activeDevices;
    private long totalTelemetry;
    private long totalAlerts;
    private long criticalAlerts;

    public DashboardSummary() {
    }

    public DashboardSummary(long totalDevices,
                            long activeDevices,
                            long totalTelemetry,
                            long totalAlerts,
                            long criticalAlerts) {

        this.totalDevices = totalDevices;
        this.activeDevices = activeDevices;
        this.totalTelemetry = totalTelemetry;
        this.totalAlerts = totalAlerts;
        this.criticalAlerts = criticalAlerts;
    }

    public long getTotalDevices() {
        return totalDevices;
    }

    public void setTotalDevices(long totalDevices) {
        this.totalDevices = totalDevices;
    }

    public long getActiveDevices() {
        return activeDevices;
    }

    public void setActiveDevices(long activeDevices) {
        this.activeDevices = activeDevices;
    }

    public long getTotalTelemetry() {
        return totalTelemetry;
    }

    public void setTotalTelemetry(long totalTelemetry) {
        this.totalTelemetry = totalTelemetry;
    }

    public long getTotalAlerts() {
        return totalAlerts;
    }

    public void setTotalAlerts(long totalAlerts) {
        this.totalAlerts = totalAlerts;
    }

    public long getCriticalAlerts() {
        return criticalAlerts;
    }

    public void setCriticalAlerts(long criticalAlerts) {
        this.criticalAlerts = criticalAlerts;
    }
}