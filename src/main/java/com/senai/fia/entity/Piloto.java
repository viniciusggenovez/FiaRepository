package com.senai.fia.entity;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table
@Entity(name = "piloto")
public class Piloto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", unique = true, nullable = false)
    private Integer id;

    @Column(name = "nome", nullable = false)
    private String nome;

    @Column(name = "idade")
    private Integer idade;

    @Column(name = "numero", unique = true, nullable = false)
    private Integer numero;

    @Column(name = "carteira", nullable = false)
    private String carteira;

    @Column(name = "pontuacao")
    private double pontuacao;
}