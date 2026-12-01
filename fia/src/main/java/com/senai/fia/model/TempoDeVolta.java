package com.senai.fia.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.sql.Time;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "Tempo de Volta")
@Entity

public class TempoDeVolta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "tempo", nullable = false)
    private Integer tempo;

    @Column(name = "pista", nullable = false)
    private String pista;

    @ManyToOne
    @JoinColumn(name = "piloto", nullable = false)
    private Piloto piloto;

    @ManyToOne
    @JoinColumn(name = "carro", nullable = false)
    private Carro carro;
}
