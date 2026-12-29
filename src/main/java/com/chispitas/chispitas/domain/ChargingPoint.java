package com.chispitas.chispitas.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity(name = "charger")
@Table(name = "chargers")


public class ChargingPoint {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "charger_type")
    private String chargerType;

    @Column(name = "last_inspection")
    private LocalDate lastInspection;

    @Column(name = "charger_available")
    private Boolean chargerAvailable;

    @Column(name = "charger_power")
    private Float chargerPower;

    @Column(name = "charger_company")
    private String chargerCompany;

    @Column(name = "price")
    private Float price;

    @Column(name = "number_of_points")
    private Integer numberPoints;

    @Column(name = "latitude")
    private Double latitude;

    @Column(name = "longitude")
    private Double longitude;


}
