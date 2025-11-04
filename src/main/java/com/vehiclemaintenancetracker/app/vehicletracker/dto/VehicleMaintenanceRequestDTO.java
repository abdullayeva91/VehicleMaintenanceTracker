package com.vehiclemaintenancetracker.app.vehicletracker.dto;

import com.vehiclemaintenancetracker.app.vehicletracker.ServiceType;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class VehicleMaintenanceRequestDTO {
    @NotBlank
    @Pattern(regexp = "10-AB-123",
            message = "10-AB-123")
    private String plateNumber;

    @NotBlank(message = "Name cannot be blank")
    private String ownerName;

    @NotNull(message = "Type cannot be null")
    private ServiceType serviceType;

    @Positive(message = "price cannot be zero")
    private Double cost;

    @PastOrPresent
    private LocalDateTime serviceData;
}
