package com.fglannaweb.sistemanotificacaoeventoscorporativos.controllers;

import com.fglannaweb.sistemanotificacaoeventoscorporativos.model.Evento;
import com.fglannaweb.sistemanotificacaoeventoscorporativos.services.EventoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/eventos")
public class EventoController {

    private final EventoService eventoService;

    public EventoController(EventoService eventoService) {
        this.eventoService = eventoService;
    }

    @PostMapping
    public ResponseEntity<Evento> criarEvento(@RequestBody Evento evento) {
        Evento eventoSalvo = eventoService.criarEvento(evento);
        return ResponseEntity.ok(eventoSalvo);
    }
}