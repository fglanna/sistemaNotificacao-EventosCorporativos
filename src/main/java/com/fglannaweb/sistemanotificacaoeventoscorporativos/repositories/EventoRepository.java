package com.fglannaweb.sistemanotificacaoeventoscorporativos.repositories;

import com.fglannaweb.sistemanotificacaoeventoscorporativos.model.Evento;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventoRepository extends JpaRepository<Evento,Long> {
}
