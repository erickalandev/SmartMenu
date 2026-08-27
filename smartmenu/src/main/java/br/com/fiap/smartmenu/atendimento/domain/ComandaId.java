package br.com.fiap.smartmenu.atendimento.domain;

import java.util.UUID;

public record ComandaId(UUID id) {

    public static ComandaId gerarComandaId() {
        return new ComandaId(UUID.randomUUID());
    }
}
