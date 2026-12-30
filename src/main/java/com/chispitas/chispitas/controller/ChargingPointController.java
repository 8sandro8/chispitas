package com.chispitas.chispitas.controller;

import com.chispitas.chispitas.domain.ChargingPoint;
import com.chispitas.chispitas.exception.ChargingPointNotFoundException;
import com.chispitas.chispitas.exception.ErrorDTO;
import com.chispitas.chispitas.service.ChargingPointService;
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
        dto.setErrorMessage("Cargador no válido");

        ex.getBindingResult().getAllErrors().forEach(error ->{
            FieldError fieldError = (FieldError) error;
            dto.getErrors().put(fieldError.getField(), fieldError.getDefaultMessage());
        });

        return new ResponseEntity<>(dto, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorDTO> handleHttpMessageNotReadableException(HttpMessageNotReadableException e) {
        ErrorDTO errorJson = new ErrorDTO();
        errorJson.setErrorCode(400);
        errorJson.setErrorMessage("Error cargador no válido");
        return new ResponseEntity<>(errorJson, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ErrorDTO> handleMethodArgumentTypeMismatchException(MethodArgumentTypeMismatchException e) {
        ErrorDTO errorABC = new ErrorDTO();
        errorABC.setErrorCode(400);
        errorABC.setErrorMessage("Error cargador no válido");
        return new ResponseEntity<>(errorABC, HttpStatus.BAD_REQUEST);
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