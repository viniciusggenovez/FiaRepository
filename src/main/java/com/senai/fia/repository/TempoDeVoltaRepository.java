package com.senai.fia.repository;

import com.senai.fia.entity.TempoDeVolta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TempoDeVoltaRepository
        extends JpaRepository<TempoDeVolta, Integer> {
}
