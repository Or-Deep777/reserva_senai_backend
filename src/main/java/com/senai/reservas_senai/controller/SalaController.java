package com.senai.reservas_senai.controller;


import com.senai.reservas_senai.model.Sala;
import com.senai.reservas_senai.repository.SalaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/salas")
@CrossOrigin("*")
public class SalaController {

    @Autowired
    private SalaRepository repository;

    @PostMapping
    public Sala salvar(@RequestBody Sala sala){
        return repository.save(sala);
    }


    @GetMapping
    public List<Sala> listar(){
        return repository.findAll();
    }

}
