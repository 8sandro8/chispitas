package com.chispitas.chispitas.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "chargers")


public class ChargingPoint {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "charger_type")
    @NotBlank(message = "El tipo de cargador es obligatorio")
    private String chargerType;

    @Column(name = "last_inspection")
    private LocalDate lastInspection;

    @Column(name = "available")
    private Boolean available;

    @Min(0)
    @Column(name = "power_kw")
    private Float powerKw;

    @Column(name = "charger_company")
    private String chargerCompany;

    @Column(name = "price_per_kwh")
    private Float pricePerKwh;

    @Column(name = "number_of_plugs")
    private Integer numberOfPlugs;

    @NotNull
    @Column(name = "latitude")
    private Double latitude;

    @NotNull
    @Column(name = "longitude")
    private Double longitude;
}
