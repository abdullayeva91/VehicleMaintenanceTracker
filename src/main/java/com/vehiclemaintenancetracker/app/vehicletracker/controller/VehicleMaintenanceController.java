package com.vehiclemaintenancetracker.app.vehicletracker.controller;

import com.vehiclemaintenancetracker.app.vehicletracker.dto.VehicleMaintenanceRequestDTO;
import com.vehiclemaintenancetracker.app.vehicletracker.dto.VehicleMaintenanceResponseDTO;
import com.vehiclemaintenancetracker.app.vehicletracker.mapper.VehicleMaintenanceMapper;
import com.vehiclemaintenancetracker.app.vehicletracker.model.VehicleMaintenance;
import com.vehiclemaintenancetracker.app.vehicletracker.service.VehicleService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/maintenances")
public class VehicleMaintenanceController {
    private final VehicleService vehicleService;
    private final VehicleMaintenanceMapper vehicleMaintenanceMapper;


    public VehicleMaintenanceController(VehicleService vehicleService, VehicleMaintenanceMapper vehicleMaintenanceMapper) {
        this.vehicleService = vehicleService;
        this.vehicleMaintenanceMapper = vehicleMaintenanceMapper;
    }
    @GetMapping
    public ResponseEntity<List<VehicleMaintenanceResponseDTO>> getAllMaintenances(){
        return ResponseEntity.ok(vehicleService.getAllMaintenances());
    }
    @GetMapping("/{id}")
    public ResponseEntity<VehicleMaintenanceResponseDTO> getMaintenanceById(@PathVariable Long id){
        return ResponseEntity.ok(vehicleService.getMaintenanceById(id));

    }
    @PostMapping
    public ResponseEntity<VehicleMaintenanceResponseDTO> addMaintenance (@Valid @RequestBody VehicleMaintenanceRequestDTO dto){
        return ResponseEntity.status(HttpStatus.CREATED).body(vehicleService.createMaintenance(dto));
    }
    @PutMapping("/{id}")
    public ResponseEntity<VehicleMaintenanceResponseDTO> updateMaintenance (@PathVariable Long id, @Valid @RequestBody VehicleMaintenanceRequestDTO dto){
        return ResponseEntity.ok(vehicleService.updateMaintenance(id,dto));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity <VehicleMaintenance> delete(@PathVariable Long id){
        vehicleService.deleteMaintenance(id);
        return ResponseEntity.noContent().build();

    }

}
