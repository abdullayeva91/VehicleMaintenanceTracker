package com.vehiclemaintenancetracker.app.vehicletracker.service;

import com.vehiclemaintenancetracker.app.vehicletracker.dto.VehicleMaintenanceRequestDTO;
import com.vehiclemaintenancetracker.app.vehicletracker.dto.VehicleMaintenanceResponseDTO;
import com.vehiclemaintenancetracker.app.vehicletracker.exception.custom.InvalidServiceTypeException;
import com.vehiclemaintenancetracker.app.vehicletracker.exception.custom.MaintenanceNotFoundException;
import com.vehiclemaintenancetracker.app.vehicletracker.mapper.VehicleMaintenanceMapper;
import com.vehiclemaintenancetracker.app.vehicletracker.model.VehicleMaintenance;
import com.vehiclemaintenancetracker.app.vehicletracker.repository.VehicleRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class VehicleService {
    private final VehicleRepository vehicleRepository;
    private final VehicleMaintenanceMapper vehicleMaintenanceMapper;

    public VehicleService(VehicleRepository vehicleRepository, VehicleMaintenanceMapper vehicleMaintenanceMapper) {
        this.vehicleRepository = vehicleRepository;
        this.vehicleMaintenanceMapper = vehicleMaintenanceMapper;
    }
    public List<VehicleMaintenanceResponseDTO> getAllMaintenances(){
        return vehicleRepository.findAll().stream()
                .map(vehicleMaintenanceMapper::toDto)
                .collect(Collectors.toList());
    }

    public VehicleMaintenanceResponseDTO getMaintenanceById(Long id){
        VehicleMaintenance vehicleMaintenance = vehicleRepository.findById(id)
                .orElseThrow(()-> new MaintenanceNotFoundException("Vehicle not found by id"+id));
        return vehicleMaintenanceMapper.toDto(vehicleMaintenance);

    }
    public VehicleMaintenanceResponseDTO createMaintenance(VehicleMaintenanceRequestDTO dto){
        VehicleMaintenance vehicleMaintenance = vehicleMaintenanceMapper.toEntity(dto);
        vehicleRepository.save(vehicleMaintenance);
        return vehicleMaintenanceMapper.toDto(vehicleMaintenance);
    }
    public VehicleMaintenanceResponseDTO updateMaintenance(Long id, VehicleMaintenanceRequestDTO dto){
        VehicleMaintenance oldVehicle = vehicleRepository.findById(id)
                .orElseThrow(()-> new MaintenanceNotFoundException("Not found"));
        oldVehicle.setPlateNumber(dto.getPlateNumber());
        oldVehicle.setServiceType(dto.getServiceType());
        oldVehicle.setServiceType(dto.getServiceType());
        oldVehicle.setServiceData(dto.getServiceData());
        vehicleRepository.save(oldVehicle);
        return vehicleMaintenanceMapper.toDto(oldVehicle);
    }
    public void deleteMaintenance(Long id){
        if (!vehicleRepository.existsById(id)){
            throw  new MaintenanceNotFoundException("Not found");
        }
        vehicleRepository.deleteById(id);
    }

}
