package com.senai.reservas_senai.controller;
import com.senai.reservas_senai.model.Usuario;
import com.senai.reservas_senai.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
@CrossOrigin("*")
public class UsuarioController {

    @Autowired
    private UsuarioRepository repository;


    @PostMapping
    public Usuario salvar(@RequestBody Usuario usuario){
        return repository.save(usuario);
    }


    @GetMapping
    public List<Usuario> listar(){
        return repository.findAll();
    }
}
