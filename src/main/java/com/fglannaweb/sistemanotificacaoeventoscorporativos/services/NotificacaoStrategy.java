package com.fglannaweb.sistemanotificacaoeventoscorporativos.services;

import com.fglannaweb.sistemanotificacaoeventoscorporativos.model.Usuario;
import jakarta.validation.constraints.Email;

public interface NotificacaoStrategy {

    public void enviar(Usuario usuario, String texto);

    String getTipo();
}


