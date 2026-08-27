package br.com.fiap.smartmenu.pedidos.domain;

import java.util.UUID;

public record PedidoId(UUID id) {

    public static PedidoId gerarId() {
        return new PedidoId(UUID.randomUUID());
    }
}
