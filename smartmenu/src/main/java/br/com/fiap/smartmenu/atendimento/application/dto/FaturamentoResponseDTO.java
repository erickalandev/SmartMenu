package br.com.fiap.smartmenu.atendimento.application.dto;

import java.math.BigDecimal;

public record FaturamentoResponseDTO(BigDecimal valorTotal, Integer quantidadeComandas) {
}
