package com.chispitas.chispitas.service;

import com.chispitas.chispitas.domain.ChargingPoint;
import com.chispitas.chispitas.exception.ChargingPointNotFoundException;
import com.chispitas.chispitas.repository.ChargingPointRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class ChargingPointService {
    @Autowired
    private ChargingPointRepository chargingPointRepository;

    public List<ChargingPoint> findAll() {
        return chargingPointRepository.findAll();
    }

    public ChargingPoint add(ChargingPoint charger) {
        return chargingPointRepository.save(charger);
    }

    public ChargingPoint findById(long id) throws ChargingPointNotFoundException {
        return chargingPointRepository.findById(id)
                .orElseThrow(() -> new ChargingPointNotFoundException());
    }

    public ChargingPoint update(long id, ChargingPoint chargingPoint) throws ChargingPointNotFoundException {
        findById(id);
        chargingPoint.setId(id);
        return chargingPointRepository.save(chargingPoint);
    }

    public void delete(long id) throws ChargingPointNotFoundException {
        ChargingPoint chargingPoint = findById(id);
        chargingPointRepository.delete(chargingPoint);
    }
}