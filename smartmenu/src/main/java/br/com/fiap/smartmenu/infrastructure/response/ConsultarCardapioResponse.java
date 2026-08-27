package br.com.fiap.smartmenu.infrastructure.response;

import java.math.BigDecimal;
import java.util.Set;

public record ConsultarCardapioResponse(Set<ItemCardapioDTO> itens) {
    public record ItemCardapioDTO(
            String nome,
            BigDecimal preco,
            boolean disponivel) {}
}
