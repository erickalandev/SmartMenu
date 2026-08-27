package br.com.fiap.smartmenu.atendimento.application.usecase;

import br.com.fiap.smartmenu.atendimento.domain.Comanda;
import br.com.fiap.smartmenu.atendimento.domain.ComandaRepository;
import br.com.fiap.smartmenu.restaurante.domain.mesa.Mesa;
import br.com.fiap.smartmenu.restaurante.domain.mesa.MesaRepository;
import br.com.fiap.smartmenu.shared.domain.exception.EntidadeNaoEncontradaException;
import br.com.fiap.smartmenu.shared.domain.exception.RegraNegocioException;

public class FecharComandaUseCase {

    private final ComandaRepository comandaRepository;
    private final MesaRepository mesaRepository;

    public FecharComandaUseCase(ComandaRepository comandaRepository, MesaRepository mesaRepository) {
        this.comandaRepository = comandaRepository;
        this.mesaRepository = mesaRepository;
    }

    public void executar(Integer numeroMesa) {
        if (numeroMesa == null) {
            throw new RegraNegocioException("O número da mesa é obrigatório");
        }

        Mesa mesa = mesaRepository
                .buscarPorNumero(numeroMesa)
                .orElseThrow(() -> new EntidadeNaoEncontradaException("Mesa não encontrada"));

        Comanda comanda = comandaRepository
                .buscarPorId(mesa.getComandaAtiva())
                .orElseThrow(
                        () -> new EntidadeNaoEncontradaException("Comanda não encontrada")
                );
        comanda.fechar();
        mesa.liberar();
        mesaRepository.atualizarOcupacao(mesa);
        comandaRepository.atualizarStatus(comanda);
    }
}
