package com.chispitas.chispitas.controller;

import com.chispitas.chispitas.domain.ChargingPoint;
import com.chispitas.chispitas.exception.ChargingPointNotFoundException;
import com.chispitas.chispitas.exception.ErrorDTO;
import com.chispitas.chispitas.service.ChargingPointService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ChargingPointController {

    @Autowired
    private ChargingPointService chargingPointService;

    @GetMapping("/chargers")
    public ResponseEntity<List<ChargingPoint>> getAll() {

        return new ResponseEntity<>(chargingPointService.findAll(), HttpStatus.OK);
    }

    @PostMapping("/chargers")
    public ResponseEntity<ChargingPoint> addCharger(@Valid @RequestBody ChargingPoint charger) {
        return new ResponseEntity<>(chargingPointService.add(charger), HttpStatus.CREATED);
    }

    @GetMapping("/chargers/{id}")
    public ResponseEntity<ChargingPoint> findById(@PathVariable long id) throws ChargingPointNotFoundException {
        return new ResponseEntity<>(chargingPointService.findById(id), HttpStatus.OK);
    }

    @ExceptionHandler(ChargingPointNotFoundException.class)
    public ResponseEntity<String> handleChargingPointNotFoundException(ChargingPointNotFoundException e) {
        return new ResponseEntity<>("Punto de carga no encontrado", HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorDTO> handleBadError(MethodArgumentNotValidException ex) {
        ErrorDTO dto = new ErrorDTO();
        dto.setErrorCode(400);
        dto.setErrorMessage("Cargador no válido");

        ex.getBindingResult().getAllErrors().forEach(error ->{
            FieldError fieldError = (FieldError) error;
            dto.getErrors().put(fieldError.getField(), fieldError.getDefaultMessage());
        });

        return new ResponseEntity<>(dto, HttpStatus.BAD_REQUEST);
    }

    @PutMapping("/chargers/{id}")
    public ResponseEntity<ChargingPoint> updateChargingPoint(@PathVariable long id, @Valid @RequestBody ChargingPoint chargingPoint) throws ChargingPointNotFoundException {
        return new ResponseEntity<>(chargingPointService.update(id, chargingPoint), HttpStatus.OK);
    }

    @DeleteMapping("/chargers/{id}")
    public ResponseEntity<Void> deleteChargingPoint(@PathVariable long id) throws ChargingPointNotFoundException {
        chargingPointService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}