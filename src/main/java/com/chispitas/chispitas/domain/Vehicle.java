package com.chispitas.chispitas.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.annotation.processing.Generated;
import java.time.LocalDate;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "vehicles")

public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(name = "brand")
    private String brand;

    @NotBlank
    @Pattern(regexp = "[0-9]{4}[A-Z]{3}", message = "Matricula erronea")
    @Column(name = "plate")
    private String plate;

    @Column(name = "model")
    private String model;

    @Column(name = "battery_capacity")
    private Float batteryCapacity;

    @Column(name = "range_km")
    private Float rangeKm;

    @Column(name = "purchase_date")
    private LocalDate purchaseDate;

    @Column(name = "max_power_kw")
    private Integer maxPowerKw;

    @Column(name = "main_vehicle")
    private Boolean mainVehicle;
}
