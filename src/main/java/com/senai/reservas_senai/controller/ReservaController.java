package com.senai.reservas_senai.controller;


import com.senai.reservas_senai.model.Reserva;
import com.senai.reservas_senai.service.ReservaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/reservas")
@CrossOrigin("*")
public class ReservaController {

    @Autowired
    private ReservaService service;

    @PostMapping
    public Reserva criar(@RequestBody Reserva reserva){
        return service.salvar(reserva);
    }

    @GetMapping
    public List<Reserva> listar(){
        return service.listar();
    }

}
