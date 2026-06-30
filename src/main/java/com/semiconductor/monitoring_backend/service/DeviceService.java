package com.semiconductor.monitoring_backend.service;

import com.semiconductor.monitoring_backend.entity.Device;
import com.semiconductor.monitoring_backend.repository.DeviceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DeviceService {

    @Autowired
    private DeviceRepository deviceRepository;

    public List<Device> getAllDevices() {
        return deviceRepository.findAll();
    }

    public Device getDeviceById(Long id) {
        return deviceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Device not found with id: " + id));
    }

    public Device createDevice(Device device) {
        return deviceRepository.save(device);
    }

    public List<Device> createDevices(List<Device> devices) {
    return deviceRepository.saveAll(devices);
}

    public Device updateDevice(Long id, Device updatedDevice) {
        Device existing = getDeviceById(id);
        existing.setName(updatedDevice.getName());
        existing.setType(updatedDevice.getType());
        existing.setLocation(updatedDevice.getLocation());
        existing.setStatus(updatedDevice.getStatus());
        return deviceRepository.save(existing);
    }

    public void deleteDevice(Long id) {
        Device existing = getDeviceById(id);
        deviceRepository.delete(existing);
    }
}