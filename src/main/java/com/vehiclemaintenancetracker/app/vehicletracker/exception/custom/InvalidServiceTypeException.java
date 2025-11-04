package com.vehiclemaintenancetracker.app.vehicletracker.exception.custom;

public class InvalidServiceTypeException extends RuntimeException {
    public InvalidServiceTypeException(String message) {
        super(message);
    }
}
