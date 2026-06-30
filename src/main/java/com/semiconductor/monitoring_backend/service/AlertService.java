package com.semiconductor.monitoring_backend.service;

import com.semiconductor.monitoring_backend.entity.Alert;
import com.semiconductor.monitoring_backend.repository.AlertRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AlertService {

    @Autowired
    private AlertRepository alertRepository;

    public List<Alert> getAllAlerts() {
        return alertRepository.findAll();
    }

    public Alert getAlertById(Long id) {
        return alertRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Alert not found with id : " + id));
    }

    public Alert createAlert(Alert alert) {
        return alertRepository.save(alert);
    }

    public Alert updateAlert(Long id, Alert updatedAlert) {

        Alert existing = getAlertById(id);

        existing.setAlertType(updatedAlert.getAlertType());
        existing.setMessage(updatedAlert.getMessage());
        existing.setSeverity(updatedAlert.getSeverity());
        existing.setResolved(updatedAlert.isResolved());

        return alertRepository.save(existing);
    }

    public void deleteAlert(Long id) {

        Alert existing = getAlertById(id);

        alertRepository.delete(existing);
    }

}