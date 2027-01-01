package com.chispitas.chispitas.controller;

import com.chispitas.chispitas.domain.Vehicle;
import com.chispitas.chispitas.exception.ErrorDTO;
import com.chispitas.chispitas.exception.VehicleNotFoundException;
import com.chispitas.chispitas.service.VehicleService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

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
    public ResponseEntity<Vehicle> addVehicle(@Valid @RequestBody Vehicle vehicle) {
        return new ResponseEntity<>(vehicleService.addVehicle(vehicle), HttpStatus.CREATED);
    }

    @GetMapping("/vehicles/{id}")
    public Vehicle getVehicle(@PathVariable long id) throws VehicleNotFoundException {
        return vehicleService.findById(id);
    }

    @PutMapping("/vehicles/{id}")
    public ResponseEntity<Vehicle> modifyVehicle(@PathVariable long id, @Valid @RequestBody Vehicle vehicle) throws VehicleNotFoundException {
        Vehicle newVehicle = vehicleService.modifyVehicle(id, vehicle);
        return ResponseEntity.ok(newVehicle);
    }

    @DeleteMapping("/vehicles/{id}")
    public ResponseEntity<?> deleteVehicle(@PathVariable long id) throws VehicleNotFoundException {
        vehicleService.deleteVehicleById(id);
        return ResponseEntity.noContent().build();
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorDTO> handleException(Exception e) {
        ErrorDTO errorDTO = new ErrorDTO();
        errorDTO.setErrorCode(500);
        errorDTO.setErrorMessage("Error interno del servidor");
        return new ResponseEntity<>(errorDTO, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorDTO> handleBadError(MethodArgumentNotValidException ex) {
        ErrorDTO dto = new ErrorDTO();
        dto.setErrorCode(400);
        dto.setErrorMessage("Vehiculo no válido");

        ex.getBindingResult().getAllErrors().forEach(error ->{
            FieldError fieldError = (FieldError) error;
            dto.getErrors().put(fieldError.getField(), fieldError.getDefaultMessage());
        });

        return new ResponseEntity<>(dto, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(VehicleNotFoundException.class)
    public ResponseEntity<ErrorDTO> handleVehicleNotFoundException(VehicleNotFoundException e) {
        ErrorDTO errorDTO = new ErrorDTO();
        errorDTO.setErrorCode(404);
        errorDTO.setErrorMessage("Este vehículo no existe");
        return new ResponseEntity<>(errorDTO, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ErrorDTO> handleMethodArgumentTypeMismatchException(MethodArgumentTypeMismatchException e) {
        ErrorDTO errorABC = new ErrorDTO();
        errorABC.setErrorCode(400);
        errorABC.setErrorMessage("Error el id no es válido");
        return new ResponseEntity<>(errorABC, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorDTO> handleHttpMessageNotReadableException(HttpMessageNotReadableException e) {
        ErrorDTO errorJson = new ErrorDTO();
        errorJson.setErrorCode(400);
        errorJson.setErrorMessage("Vehiculo no válido");
        return new ResponseEntity<>(errorJson, HttpStatus.BAD_REQUEST);
    }
}
