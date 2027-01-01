package com.chispitas.chispitas.service;

import com.chispitas.chispitas.domain.Vehicle;
import com.chispitas.chispitas.exception.VehicleNotFoundException;
import com.chispitas.chispitas.repository.VehicleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VehicleService {

    @Autowired
    private VehicleRepository vehicleRepository;

    public List<Vehicle> findAll() {
        return vehicleRepository.findAll();
    }

    public Vehicle addVehicle(Vehicle vehicle) {
        return vehicleRepository.save(vehicle);
    }

    public Vehicle findById(long id) throws VehicleNotFoundException {
        return vehicleRepository.findById(id)
                .orElseThrow(() -> new VehicleNotFoundException("Vehículo no encontrado"));
    }

    public Vehicle modifyVehicle(long id, Vehicle newVehicle) throws VehicleNotFoundException {
        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new VehicleNotFoundException("Vehiculo no encontrado"));
        newVehicle.setId(vehicle.getId());
        return vehicleRepository.save(newVehicle);
    }

    public void deleteVehicleById(long vehicleId) throws VehicleNotFoundException {
        Vehicle vehicle = vehicleRepository.findById(vehicleId)
                .orElseThrow(VehicleNotFoundException::new);
        vehicleRepository.delete(vehicle);
    }
}
