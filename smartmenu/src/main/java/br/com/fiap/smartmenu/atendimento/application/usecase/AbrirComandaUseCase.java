package br.com.fiap.smartmenu.atendimento.application.usecase;

import br.com.fiap.smartmenu.atendimento.domain.Comanda;
import br.com.fiap.smartmenu.atendimento.domain.ComandaId;
import br.com.fiap.smartmenu.atendimento.domain.ComandaRepository;
import br.com.fiap.smartmenu.restaurante.domain.mesa.Mesa;
import br.com.fiap.smartmenu.restaurante.domain.mesa.MesaRepository;
import br.com.fiap.smartmenu.shared.domain.exception.EntidadeNaoEncontradaException;

public class AbrirComandaUseCase {

    private final ComandaRepository comandaRepository;
    private final MesaRepository mesaRepository;

    public AbrirComandaUseCase(ComandaRepository comandaRepository, MesaRepository mesaRepository) {
        this.comandaRepository = comandaRepository;
        this.mesaRepository = mesaRepository;
    }

    public Comanda executar(Integer numeroMesa) {

        Mesa mesa = mesaRepository.buscarPorNumero(numeroMesa)
                .orElseThrow(() -> new EntidadeNaoEncontradaException("Mesa não encontrada"));

        Comanda comanda = new Comanda(ComandaId.gerarComandaId(), numeroMesa);
        mesa.ocupar(comanda.getComandaId());
        mesaRepository.atualizarOcupacao(mesa);
        return comandaRepository.salvar(comanda);
    }
}
