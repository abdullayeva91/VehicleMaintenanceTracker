package com.vehiclemaintenancetracker.app.vehicletracker.exception.custom;

public class MaintenanceNotFoundException extends RuntimeException {
    public MaintenanceNotFoundException(String message) {
        super(message);
    }
}
