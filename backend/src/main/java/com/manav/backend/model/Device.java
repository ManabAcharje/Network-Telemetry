package com.manav.backend.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Device {

    private String deviceId;
    private String hostname;
    private String ipAddress;
    private String status;
}