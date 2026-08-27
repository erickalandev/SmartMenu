package br.com.fiap.smartmenu.atendimento.domain;

import br.com.fiap.smartmenu.pedidos.domain.PedidoId;
import br.com.fiap.smartmenu.shared.domain.exception.RegraNegocioException;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

public class Comanda {
    private final ComandaId comandaId;
    private final Integer numeroMesa;
    private final Set<PedidoId> pedidos;
    private BigDecimal valorTotal;
    private StatusComanda status;
    private LocalDateTime dataFechamento;

    public Comanda(ComandaId comandaId, Integer numeroMesa) {
        this.comandaId = comandaId;
        this.numeroMesa = numeroMesa;
        this.pedidos = new HashSet<>();
        this.valorTotal = BigDecimal.ZERO;
        this.status = StatusComanda.ABERTA;
    }

    public Comanda(ComandaId comandaId, Integer numeroMesa, BigDecimal valorTotal, StatusComanda status, LocalDateTime dataFechamento) {
        this.comandaId = comandaId;
        this.numeroMesa = numeroMesa;
        this.pedidos = new HashSet<>();
        this.valorTotal = valorTotal;
        this.status = status;
        this.dataFechamento = dataFechamento;
    }

    public void adicionarPedido(PedidoId pedidoId, BigDecimal valorPedido) {
        validarStatus();
        pedidos.add(pedidoId);
        valorTotal = valorTotal.add(valorPedido);
    }

    public void fechar() {
        validarStatus();
        status = StatusComanda.FECHADA;
        this.dataFechamento = LocalDateTime.now();
    }

    private void validarStatus() {
        if(status != StatusComanda.ABERTA) {
            throw new RegraNegocioException("A comanda está fechada.");
        }
    }

    public ComandaId getComandaId() {
        return comandaId;
    }

    public Integer getNumeroMesa() {
        return numeroMesa;
    }

    public Set<PedidoId> getPedidos() {
        return Set.copyOf(pedidos);
    }

    public BigDecimal getValorTotal() {
        return valorTotal;
    }

    public StatusComanda getStatus() {
        return status;
    }

    public LocalDateTime getDataFechamento() {
        return dataFechamento;
    }
}