package com.fglannaweb.sistemanotificacaoeventoscorporativos.services;

import com.fglannaweb.sistemanotificacaoeventoscorporativos.model.Evento;
import com.fglannaweb.sistemanotificacaoeventoscorporativos.model.Usuario;
import com.fglannaweb.sistemanotificacaoeventoscorporativos.repositories.EventoRepository;
import com.fglannaweb.sistemanotificacaoeventoscorporativos.repositories.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EventoService {

    private final EventoRepository eventoRepository;
    private final UsuarioRepository usuarioRepository;
    private final NotificacaoService notificacaoService;

    public EventoService(EventoRepository eventoRepository, UsuarioRepository usuarioRepository, NotificacaoService notificacaoService) {
        this.eventoRepository = eventoRepository;
        this.usuarioRepository = usuarioRepository;
        this.notificacaoService = notificacaoService;
    }

    public Evento criarEvento(Evento evento) {
        Evento eventoSalvo = eventoRepository.save(evento);
        List<Usuario> usuarios = usuarioRepository.findAll();
        String mensagem = "Novo evento corporativo: " + eventoSalvo.getNome() + " agendado para " + eventoSalvo.getData();
        usuarios.forEach(usuario -> notificacaoService.enviarNotificacao(usuario, mensagem));
        return eventoSalvo;
    }
}
