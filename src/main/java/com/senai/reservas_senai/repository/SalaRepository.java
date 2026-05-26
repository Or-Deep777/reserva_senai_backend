package com.senai.reservas_senai.repository;

import com.senai.reservas_senai.model.Sala;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SalaRepository extends JpaRepository<Sala, Long> {
}
