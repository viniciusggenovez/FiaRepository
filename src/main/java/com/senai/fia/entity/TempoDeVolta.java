package com.senai.fia.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table
@Entity(name = "tempoDeVolta")
public class TempoDeVolta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", unique = true, nullable = false)
    private Integer id;

    @Column(name = "tempo")
    private LocalTime tempo;

    @Column(name = "id_pista")
    private Integer id_pista;

    @Column(name = "id_piloto")
    private Integer id_piloto;

    @Column(name = "id_carro")
    private Integer id_Carro;


    public void setPiloto_id(Integer id) {
    }

    public void setPista_id (Integer id) {
    }

    public void setCarro_id(Integer id) {
    }
}
