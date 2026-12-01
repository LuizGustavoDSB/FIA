package com.senai.fia.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

    @Getter
    @Setter
    @AllArgsConstructor
    @NoArgsConstructor
    @Table(name = "Pista")
    @Entity

    public class Pista {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Integer id;

        @Column(name = "nome", nullable = false)
        private String nome;

        @Column(name = "pais", nullable = false)
        private String pais;

        @Column(name = "metros", nullable = false)
        private int metros;

        @Column(name = "tipo", nullable = false)
        private String tipo;

    }
