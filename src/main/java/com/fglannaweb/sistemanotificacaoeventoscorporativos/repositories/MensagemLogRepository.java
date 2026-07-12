package com.fglannaweb.sistemanotificacaoeventoscorporativos.repositories;

import com.fglannaweb.sistemanotificacaoeventoscorporativos.model.MensagemLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MensagemLogRepository extends JpaRepository<MensagemLog,Long> {
}
