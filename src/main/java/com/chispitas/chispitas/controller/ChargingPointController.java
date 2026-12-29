package com.chispitas.chispitas.controller;

import com.chispitas.chispitas.domain.ChargingPoint;
import com.chispitas.chispitas.service.ChargingPointService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ChargingPointController {

    @Autowired
    private ChargingPointService chargingPointService;

    @GetMapping("/chargers")
    public ResponseEntity<List<ChargingPoint>> getAll() {
        return new ResponseEntity<>(chargingPointService.findAll(), HttpStatus.OK);
    }
}
