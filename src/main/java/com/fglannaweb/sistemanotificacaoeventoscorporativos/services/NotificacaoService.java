package com.fglannaweb.sistemanotificacaoeventoscorporativos.services;

import com.fglannaweb.sistemanotificacaoeventoscorporativos.model.Usuario;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class NotificacaoService {

    private final Map<String, NotificacaoStrategy>  strategies = new HashMap<>();

    public NotificacaoService(List<NotificacaoStrategy> strategiaList) {
        strategiaList.forEach(str -> strategies.put(str.getTipo(), str));

    }

    public void enviarNotificacao(Usuario usuario, String texto) {

        String tipo = usuario.getTipoNotificacao();
        NotificacaoStrategy strategy = strategies.get(tipo);

        if (strategy != null) {
            strategy.enviar(usuario, texto);
        }else {
            throw new IllegalArgumentException("Estratégia de notificação não encontrada para este tipo: " + tipo);
        }



    }

}
