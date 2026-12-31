package com.chispitas.chispitas.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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

    @NotBlank
    @Column(name = "username")
    private String username;

    @NotBlank
    @Column
    private String password;

    @NotBlank
    @Email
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
