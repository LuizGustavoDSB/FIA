package com.senai.fia.model;

import jakarta.persistence.*;
import lombok.*;

import java.sql.Date;
import java.time.LocalDate;
import java.time.Year;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "Carro")
@Entity

public class Carro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "modelo", nullable = false)
    private String modelo;

    @Column(name = "ano", nullable = false)
    private Integer ano;

    @Column(name = "whp", nullable = false)
    private Double whp;

    @Column(name = "peso", nullable = false)
    private Double peso;

    @Column(name = "marca")
    private String marca;

    @Column(name = "identificador")
    private String identificador;

}
