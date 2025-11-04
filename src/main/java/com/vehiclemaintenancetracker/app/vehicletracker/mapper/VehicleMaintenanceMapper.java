package com.vehiclemaintenancetracker.app.vehicletracker.mapper;

import com.vehiclemaintenancetracker.app.vehicletracker.dto.VehicleMaintenanceRequestDTO;
import com.vehiclemaintenancetracker.app.vehicletracker.dto.VehicleMaintenanceResponseDTO;
import com.vehiclemaintenancetracker.app.vehicletracker.model.VehicleMaintenance;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface VehicleMaintenanceMapper {

    VehicleMaintenance toEntity(VehicleMaintenanceRequestDTO vehicleDto);
    VehicleMaintenanceResponseDTO toDto (VehicleMaintenance vehicleMaintenance);

}
