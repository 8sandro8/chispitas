package com.chispitas.chispitas.repository;

import com.chispitas.chispitas.domain.ChargingPoint;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ChargingPointRepository extends CrudRepository<ChargingPoint, Long> {
    List<ChargingPoint> findAll();
}
