package com.chispitas.chispitas.controller;

import com.chispitas.chispitas.domain.Vehicle;
import com.chispitas.chispitas.exception.ErrorDTO;
import com.chispitas.chispitas.exception.UserNotFoundException;
import com.chispitas.chispitas.exception.VehicleNotFoundException;
import com.chispitas.chispitas.service.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class VehicleController {

    @Autowired
    private VehicleService vehicleService;

    @GetMapping("/vehicles")
    public ResponseEntity<List<Vehicle>> getVehicles() {
        List<Vehicle> vehicles = vehicleService.findAll();
        return ResponseEntity.ok(vehicles);
    }

    @PostMapping("/vehicles")
    public ResponseEntity<Vehicle> addVehicle(@RequestBody Vehicle vehicle) {
        return new ResponseEntity<>(vehicleService.addVehicle(vehicle), HttpStatus.CREATED);
    }

    @GetMapping("/vehicles/{id}")
    public Vehicle getVehicle(@PathVariable long id) throws VehicleNotFoundException {
        return vehicleService.findById(id);
    }

    @PutMapping("/vehicles/{id}")
    public ResponseEntity<Vehicle> modifyVehicle(@PathVariable long id, @RequestBody Vehicle vehicle) throws VehicleNotFoundException {
        Vehicle newVehicle = vehicleService.modifyVehicle(id, vehicle);
        return ResponseEntity.ok(newVehicle);
    }

    @DeleteMapping("/vehicles/{id}")
    public ResponseEntity<?> deleteVehicle(@PathVariable long id) throws VehicleNotFoundException {
        vehicleService.deleteVehicleById(id);
        return ResponseEntity.noContent().build();
    }

    @ExceptionHandler(VehicleNotFoundException.class)
    public ResponseEntity<ErrorDTO> handleVehicleNotFoundException(VehicleNotFoundException e) {
        ErrorDTO errorDTO = new ErrorDTO();
        errorDTO.setErrorCode(404);
        errorDTO.setErrorMessage("Este vehículo no existe");
        return new ResponseEntity<>(errorDTO, HttpStatus.NOT_FOUND);
    }

}
