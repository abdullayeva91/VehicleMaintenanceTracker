package com.vehiclemaintenancetracker.app.vehicletracker.dto;

import com.vehiclemaintenancetracker.app.vehicletracker.ServiceType;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class VehicleMaintenanceResponseDTO {
    private Long id;

    private String plateNumber;
    private String ownerName;
    private ServiceType serviceType;
    private Double cost;
    private LocalDateTime serviceData;

}
