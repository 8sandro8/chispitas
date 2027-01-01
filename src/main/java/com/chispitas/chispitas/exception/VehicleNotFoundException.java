package com.chispitas.chispitas.exception;

public class VehicleNotFoundException extends Exception {

    public VehicleNotFoundException(String message) {
        super(message);
    }

    public VehicleNotFoundException() {
        super("Vehículo no encontrado");
    }
}
