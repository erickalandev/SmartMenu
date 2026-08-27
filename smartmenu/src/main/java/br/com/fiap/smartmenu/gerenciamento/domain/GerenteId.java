package br.com.fiap.smartmenu.gerenciamento.domain;

import java.util.UUID;

public record GerenteId(UUID id) {

    public static GerenteId gerarId() {
        return new GerenteId(UUID.randomUUID());
    }
}
