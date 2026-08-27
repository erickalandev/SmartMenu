package br.com.fiap.smartmenu.restaurante.domain.cardapio;

import java.math.BigDecimal;

public class ItemCardapio {

    private Long itemCardapioId;
    private final String nome;
    private BigDecimal preco;
    private boolean disponivel;

    public ItemCardapio(String nome, BigDecimal preco) {
        this.nome = nome;
        this.preco = preco;
        this.disponivel = true;
    }

    public ItemCardapio(Long itemCardapioId, String nome, BigDecimal preco, boolean disponivel) {
        this.itemCardapioId = itemCardapioId;
        this.nome = nome;
        this.preco = preco;
        this.disponivel = disponivel;
    }

    public Long getItemCardapioId() {
        return itemCardapioId;
    }

    public String getNome() {
        return nome;
    }

    public BigDecimal getPreco() {
        return preco;
    }

    public boolean isDisponivel() {
        return disponivel;
    }


    @Override
    public boolean equals(Object obj) {

        if (this == obj) return true;
        if (!(obj instanceof ItemCardapio outro)) return false;

        return nome.equalsIgnoreCase(outro.nome);
    }

    @Override
    public int hashCode() {
        return nome.toLowerCase().hashCode();
    }

}
