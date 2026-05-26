package com.senai.reservas_senai.repository;

import com.senai.reservas_senai.model.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReservaRepository extends JpaRepository<Reserva, Long> {
    List<Reserva> id(long id);
}
