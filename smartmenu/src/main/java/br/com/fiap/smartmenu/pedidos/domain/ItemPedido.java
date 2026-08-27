package br.com.fiap.smartmenu.pedidos.domain;

import java.math.BigDecimal;

public class ItemPedido {

    private Long id;
    private PedidoId pedidoId;
    private String nome;
    private Integer quantidade;
    private BigDecimal precoUnitario;

    public ItemPedido(String nome, Integer quantidade, BigDecimal precoUnitario) {
        this.nome = nome;
        this.quantidade = quantidade;
        this.precoUnitario = precoUnitario;
    }

    public ItemPedido(Long id, String nome, Integer quantidade, BigDecimal precoUnitario) {
        this.id = id;
        this.nome = nome;
        this.quantidade = quantidade;
        this.precoUnitario = precoUnitario;
    }

    public Long getId() {
        return id;
    }
    public String getNome() {
        return nome;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public BigDecimal getPrecoUnitario() {
        return precoUnitario;
    }

    public BigDecimal calcularSubTotal() {
        return precoUnitario.multiply(BigDecimal.valueOf(quantidade));
    }
}
