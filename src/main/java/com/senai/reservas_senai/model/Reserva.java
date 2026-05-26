package com.senai.reservas_senai.model;


import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Data
public class Reserva {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate data;

    @JsonFormat(pattern = "HH:mm")
    private LocalTime horaInicio;

    @JsonFormat(pattern = "HH:mm")
    private LocalTime horaFim;

    @Enumerated(EnumType.STRING)
    private StatusReserva status;
    @ManyToOne
    @JsonIgnoreProperties("reservas")
    private Usuario usuario;

    @ManyToOne
    @JsonIgnoreProperties("reservas")
    private Sala sala;
}
