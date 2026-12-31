package com.chispitas.chispitas.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "users")

public class User {
    @Id

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "username")
    private String username;

    @Column
    private String password;

    @Column
    private String email;

    @Column
    private String name;

    @Column
    private LocalDate registerDate;

    @Column
    private Boolean active;

    @Column
    private Float maxDistanceKm;

    @Column
    private Integer minPlugs;
}
