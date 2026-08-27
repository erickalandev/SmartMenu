package br.com.fiap.smartmenu.atendimento.application.usecase;

import br.com.fiap.smartmenu.atendimento.application.dto.FaturamentoResponseDTO;
import br.com.fiap.smartmenu.atendimento.domain.Comanda;
import br.com.fiap.smartmenu.atendimento.domain.ComandaRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class ConsultarFaturamentoUseCase {

    private final ComandaRepository comandaRepository;

    public ConsultarFaturamentoUseCase(ComandaRepository comandaRepository) {
        this.comandaRepository = comandaRepository;
    }

    public FaturamentoResponseDTO executar(LocalDate dataInicio, LocalDate dataFim) {
       List<Comanda> comandas = comandaRepository.buscarComandasFechadasEntreDatas(
                dataInicio,
                dataFim);

       BigDecimal valorTotal = comandas.stream()
               .map(Comanda::getValorTotal)
               .reduce(BigDecimal.ZERO, BigDecimal::add);

       return new FaturamentoResponseDTO(valorTotal, comandas.size());
    }
}
