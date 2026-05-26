package com.senai.reservas_senai.repository;

import com.senai.reservas_senai.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
}
