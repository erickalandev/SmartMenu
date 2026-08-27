package br.com.fiap.smartmenu.pedidos.application.usecase;

import br.com.fiap.smartmenu.pedidos.domain.Pedido;
import br.com.fiap.smartmenu.pedidos.domain.PedidoRepository;
import br.com.fiap.smartmenu.pedidos.domain.PedidoId;
import br.com.fiap.smartmenu.shared.domain.exception.EntidadeNaoEncontradaException;

public class FinalizarPedidoUseCase {

    private final PedidoRepository pedidoRepository;

    public FinalizarPedidoUseCase(PedidoRepository pedidoRepository) {
        this.pedidoRepository = pedidoRepository;
    }

    public void executar(PedidoId pedidoId) {
        Pedido pedido = pedidoRepository.buscarPorId(pedidoId)
                .orElseThrow(() -> new EntidadeNaoEncontradaException("Pedido nao encontrado."));

        pedido.finalizar();
        pedidoRepository.atualizarStatus(pedido);
    }
}
