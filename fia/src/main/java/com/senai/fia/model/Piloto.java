package com.senai.fia.model;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "piloto")
@Entity

public class Piloto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "nome", nullable = false)
    private String nome;

    @Column(name = "idade", nullable = false)
    private Integer idade;

    @Column(name = "numero", unique = true, nullable = false)
    private Integer numero;

    @Column(name = "carteira", nullable = false)
    private String carteira;

    @Column(name = "pontuacao", nullable = false)
    private Double pontuacao;
}
