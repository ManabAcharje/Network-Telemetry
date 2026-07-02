package com.manav.backend.controller;

import com.manav.backend.model.Device;
import com.manav.backend.service.DeviceService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/devices")
public class DeviceController {

    private final DeviceService deviceService;

    public DeviceController(DeviceService deviceService) {
        this.deviceService = deviceService;
    }

    @GetMapping
    public List<Device> getAllDevices() {
        return deviceService.getAllDevices();
    }

    @GetMapping("/{deviceId}")
    public Device getDevice(@PathVariable String deviceId) {
        return deviceService.getDeviceById(deviceId);
    }
}