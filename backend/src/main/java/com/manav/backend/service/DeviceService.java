package com.manav.backend.service;

import com.manav.backend.model.Device;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DeviceService {

    private final List<Device> devices = List.of(
            new Device("RTR-001", "Router-Delhi", "10.0.0.1", "ONLINE"),
            new Device("RTR-002", "Router-Mumbai", "10.0.0.2", "ONLINE"),
            new Device("RTR-003", "Router-Kolkata", "10.0.0.3", "ONLINE"),
            new Device("RTR-004", "Router-Chennai", "10.0.0.4", "ONLINE"),
            new Device("RTR-005", "Router-Bangalore", "10.0.0.5", "ONLINE")
    );

    public List<Device> getAllDevices() {
        return devices;
    }

    public Device getDeviceById(String deviceId) {
        return devices.stream()
                .filter(device -> device.getDeviceId().equals(deviceId))
                .findFirst()
                .orElse(null);
    }

    public List<Device> getDevices() {
        return devices;
    }

    public Device getRandomDevice() {
        return devices.get((int) (Math.random() * devices.size()));
    }
}