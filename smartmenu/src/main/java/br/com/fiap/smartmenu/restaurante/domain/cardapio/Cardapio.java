package br.com.fiap.smartmenu.restaurante.domain.cardapio;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

public class Cardapio {
    private final Set<ItemCardapio> itens;

    public Cardapio(Set<ItemCardapio> itens) {
        this.itens = new HashSet<>(itens);
    }

    public void adicionarItem(ItemCardapio item) {
        boolean existeItem = itens.stream()
                .anyMatch(i -> i.getNome().equalsIgnoreCase(item.getNome()));
        if (existeItem) {
            throw new IllegalArgumentException("Item já existe no cardápio: " + item.getNome());
        }
        itens.add(item);
    }

    public void removerItem(String nome) {
        itens.removeIf(item -> item.getNome().equalsIgnoreCase(nome));
    }

    public Set<ItemCardapio> obterItensDisponiveis() {
        return itens.stream()
                .filter(ItemCardapio::isDisponivel)
                .collect(Collectors.toSet());
    }

    public Set<ItemCardapio> getItens() {
        return itens;
    }
}
