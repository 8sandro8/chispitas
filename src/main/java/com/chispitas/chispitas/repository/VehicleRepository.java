package com.chispitas.chispitas.repository;

import com.chispitas.chispitas.domain.User;
import com.chispitas.chispitas.domain.Vehicle;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VehicleRepository extends CrudRepository<Vehicle, Long> {

    List<Vehicle> findAll();

}