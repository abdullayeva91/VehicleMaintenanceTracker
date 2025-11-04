package com.vehiclemaintenancetracker.app.vehicletracker.model;

import com.vehiclemaintenancetracker.app.vehicletracker.ServiceType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class VehicleMaintenance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String plateNumber;
    private String ownerName;
    private ServiceType serviceType;
    private Double cost;
    private LocalDateTime serviceData;

}
