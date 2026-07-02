
package com.manav.backend.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Telemetry {

    private String deviceId;

    private double cpuUsage;

    private double memoryUsage;

    private double throughput;

    private double latency;

    private double packetLoss;

    private String status;

    private long timestamp;
}
