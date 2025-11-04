package com.vehiclemaintenancetracker.app.vehicletracker.repository;

import com.vehiclemaintenancetracker.app.vehicletracker.model.VehicleMaintenance;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VehicleRepository extends JpaRepository<VehicleMaintenance,Long> {

    List<VehicleMaintenance> id(Long id);
}
