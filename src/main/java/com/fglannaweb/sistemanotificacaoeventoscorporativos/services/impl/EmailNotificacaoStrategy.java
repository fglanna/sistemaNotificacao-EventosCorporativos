package com.fglannaweb.sistemanotificacaoeventoscorporativos.services.impl;

import com.fglannaweb.sistemanotificacaoeventoscorporativos.model.Usuario;
import com.fglannaweb.sistemanotificacaoeventoscorporativos.services.NotificacaoStrategy;
import org.springframework.stereotype.Component;

@Component
public class EmailNotificacaoStrategy implements NotificacaoStrategy {

    @Override
    public void enviar(Usuario usuario, String texto) {
        System.out.println("Enviando Email para " + usuario.getEmail() + ": " + texto);

    }

    @Override
    public String getTipo() {
        return "EMAIL";

    }
}
