package br.com.fiap.smartmenu.restaurante.application.usecase;

import br.com.fiap.smartmenu.restaurante.domain.cardapio.Cardapio;
import br.com.fiap.smartmenu.restaurante.domain.cardapio.CardapioRepository;
import br.com.fiap.smartmenu.shared.domain.exception.EntidadeNaoEncontradaException;

public class ConsultarCardapioUseCase {

    private final CardapioRepository cardapioRepository;

    public ConsultarCardapioUseCase(CardapioRepository cardapioRepository) {
        this.cardapioRepository = cardapioRepository;
    }

    public Cardapio executar() {
        Cardapio cardapio = cardapioRepository.buscarCardapio();
        if(cardapio == null) {
            throw new EntidadeNaoEncontradaException("Cardápio não encontrado");
        }
        return cardapio;
    }
}
