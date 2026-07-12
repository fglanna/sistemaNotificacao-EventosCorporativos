package com.fglannaweb.sistemanotificacaoeventoscorporativos;

import com.fglannaweb.sistemanotificacaoeventoscorporativos.model.Usuario;
import com.fglannaweb.sistemanotificacaoeventoscorporativos.services.NotificacaoService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class SistemaNotificacaoEventosCorporativosApplicationTests {

    @Autowired
    private NotificacaoService notificacaoService;

    @Test
    void deveDispararNotificacoesCorretasBaseadoNoTipoDoUsuario() {
        // 1. Criamos um usuário fictício que prefere EMAIL
        Usuario usuarioEmail = new Usuario();
        usuarioEmail.setNome("Flávio");
        usuarioEmail.setEmail("flavio@email.com");
        usuarioEmail.setTipoNotificacao("EMAIL");

        // 2. Criamos um usuário fictício que prefere SMS
        Usuario usuarioSms = new Usuario();
        usuarioSms.setNome("Lanna");
        usuarioSms.setPhone("11999999999");
        usuarioSms.setTipoNotificacao("SMS");

        System.out.println("--- INICIANDO TESTE DO STRATEGY ---");

        // 3. Chamamos o MESMO método para os dois. O seu mapa deve decidir o destino!
        notificacaoService.enviarNotificacao(usuarioEmail, "Seu evento corporativo vai começar!");
        notificacaoService.enviarNotificacao(usuarioSms, "Seu código de ativação é 1234.");

        System.out.println("--- FIM DO TESTE ---");
    }
}


