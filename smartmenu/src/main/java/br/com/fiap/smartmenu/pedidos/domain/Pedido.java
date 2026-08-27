package br.com.fiap.smartmenu.pedidos.domain;

import br.com.fiap.smartmenu.shared.domain.exception.RegraNegocioException;

import java.math.BigDecimal;
import java.util.List;

public class Pedido {

    private final PedidoId id;
    private final List<ItemPedido> itens;
    private StatusPedido status;

    public Pedido(PedidoId id, List<ItemPedido> itens) {
        if(itens == null || itens.isEmpty()) {
            throw new RegraNegocioException("O pedido deve conter pelo menos um item.");
        }

        this.id = id;
        this.itens = itens;
        this.status = StatusPedido.CRIADO;
    }

    public Pedido(PedidoId id, StatusPedido status) {
        this.id = id;
        this.itens = List.of();
        this.status = status;
    }

    public void finalizar() {
        if(status != StatusPedido.CRIADO) {
            throw new RegraNegocioException("Somente pedidos criados podem ser finalizados.");
        }
        status = StatusPedido.FINALIZADO;
    }

    public void entregar() {
        if(status != StatusPedido.FINALIZADO) {
            throw new RegraNegocioException("Somente pedidos finalizados podem ser entregues.");
        }
        status = StatusPedido.ENTREGUE;
    }

    public BigDecimal calcularValorTotal() {
        return itens.stream()
                    .map(ItemPedido::calcularSubTotal)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public PedidoId getId() {
        return id;
    }

    public List<ItemPedido> getItens() {
        return itens;
    }

    public StatusPedido getStatus() {
        return status;
    }
}
