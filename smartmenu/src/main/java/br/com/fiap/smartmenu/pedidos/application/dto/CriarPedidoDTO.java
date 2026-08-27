package br.com.fiap.smartmenu.pedidos.application.dto;

import java.math.BigDecimal;
import java.util.List;

public record CriarPedidoDTO(Integer numeroMesa, List<ItemPedidoDTO> itens) {
    public record ItemPedidoDTO(
            Long itemCardapioId,
            String nome,
            Integer quantidade,
            BigDecimal preco
    ) { }
}