package com.manav.backend.service;

import com.manav.backend.model.Device;
import com.manav.backend.model.Telemetry;
import lombok.Getter;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;


import org.springframework.messaging.simp.SimpMessagingTemplate;

import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class TelemetryService {

    private final SimpMessagingTemplate messagingTemplate;
    @Getter
    private final Map<String, Telemetry> latestTelemetry = new ConcurrentHashMap<>();

    private final Random random = new Random();

    private final DeviceService deviceService;

    public TelemetryService(DeviceService deviceService,
                            SimpMessagingTemplate messagingTemplate) {

        this.deviceService = deviceService;
        this.messagingTemplate = messagingTemplate;
    }

    @Scheduled(fixedRate = 1000)
    public void generateTelemetry() {

        for (Device device : deviceService.getAllDevices()) {

            Telemetry telemetry = new Telemetry(
                    device.getDeviceId(),
                    20 + random.nextDouble() * 80,
                    30 + random.nextDouble() * 70,
                    100 + random.nextDouble() * 900,
                    1 + random.nextDouble() * 50,
                    random.nextDouble() * 5,
                    device.getStatus(),
                    System.currentTimeMillis()
                    
            );

            latestTelemetry.put(device.getDeviceId(), telemetry);
        }
        messagingTemplate.convertAndSend(
                "/topic/telemetry",
                latestTelemetry
        );
        System.out.println("Telemetry Updated");
    }
    

    public Telemetry getTelemetry(String deviceId) {
        return latestTelemetry.get(deviceId);
    }
}