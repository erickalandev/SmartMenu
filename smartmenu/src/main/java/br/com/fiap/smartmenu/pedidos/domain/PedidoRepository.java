package br.com.fiap.smartmenu.pedidos.domain;

import java.util.List;
import java.util.Optional;

public interface PedidoRepository {

    Pedido salvar(Pedido pedido);
    void salvarItensPedido(PedidoId pedidoId, List<ItemPedido> itens);
    Optional<Pedido> buscarPorId(PedidoId id);

    void atualizarStatus(Pedido pedido);
}
