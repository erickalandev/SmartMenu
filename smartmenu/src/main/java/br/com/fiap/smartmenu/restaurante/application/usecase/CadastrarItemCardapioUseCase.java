package br.com.fiap.smartmenu.restaurante.application.usecase;

import br.com.fiap.smartmenu.restaurante.application.dto.CadastrarItemCardapioDTO;
import br.com.fiap.smartmenu.restaurante.domain.cardapio.Cardapio;
import br.com.fiap.smartmenu.restaurante.domain.cardapio.CardapioRepository;
import br.com.fiap.smartmenu.restaurante.domain.cardapio.ItemCardapio;

import java.util.List;

public class CadastrarItemCardapioUseCase {

    private final CardapioRepository cardapioRepository;

    public CadastrarItemCardapioUseCase(CardapioRepository cardapioRepository) {
        this.cardapioRepository = cardapioRepository;
    }

    public void executar(List<CadastrarItemCardapioDTO> cadastrarItemCardapioDTO) {
        Cardapio cardapio = cardapioRepository.buscarCardapio();

        List<ItemCardapio> itens = cadastrarItemCardapioDTO.stream()
                .map(dto -> new ItemCardapio(dto.nome(), dto.preco()))
                .peek(cardapio::adicionarItem)
                .collect(java.util.stream.Collectors.toList());

        cardapioRepository.salvarTodos(itens);
    }
}
