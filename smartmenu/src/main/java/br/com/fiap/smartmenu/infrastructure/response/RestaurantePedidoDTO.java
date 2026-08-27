package br.com.fiap.smartmenu.infrastructure.response;

import br.com.fiap.smartmenu.pedidos.domain.ItemPedido;
import br.com.fiap.smartmenu.pedidos.domain.PedidoId;

import java.util.List;
import java.util.Map;

public record RestaurantePedidoDTO(Map<PedidoId, List<ItemPedido>> pedidos) {
}
