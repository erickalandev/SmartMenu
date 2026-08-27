package br.com.fiap.smartmenu.restaurante.domain.cardapio;

import java.util.List;
import java.util.Optional;

public interface CardapioRepository {

    Cardapio buscarCardapio();

    void salvarTodos(List<ItemCardapio> itens);
}
