package com.fglannaweb.sistemanotificacaoeventoscorporativos.repositories;

import com.fglannaweb.sistemanotificacaoeventoscorporativos.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario,Long> {

}
