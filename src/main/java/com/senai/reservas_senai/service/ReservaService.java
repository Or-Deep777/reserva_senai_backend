package com.senai.reservas_senai.service;

import com.senai.reservas_senai.model.Reserva;
import com.senai.reservas_senai.repository.ReservaRepository;
import org.apache.catalina.LifecycleState;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReservaService {


    @Autowired
    private ReservaRepository repository;

    public Reserva salvar(Reserva reserva){
        return repository.save(reserva);
    }

    public List<Reserva> listar(){
        return repository.findAll();
    }

    public Reserva buscarPorId(Long id){
        return repository.findById(id).
                orElseThrow(()-> new RuntimeException("Reserva não encontrada!"));
    }

    public void deletar(Long id){
        repository.deleteById(id);
    }

}
