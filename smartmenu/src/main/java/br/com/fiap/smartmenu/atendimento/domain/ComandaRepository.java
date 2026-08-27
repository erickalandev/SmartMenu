package br.com.fiap.smartmenu.atendimento.domain;

import br.com.fiap.smartmenu.pedidos.domain.PedidoId;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface ComandaRepository {

    Comanda salvar(Comanda comanda);
    Optional<Comanda> buscarPorId(ComandaId comandaId);
    List<Comanda> buscarComandasFechadasEntreDatas(LocalDate dataInicio, LocalDate dataFim);
    void vinculoComandaPedido(ComandaId comandaId, PedidoId pedidoId);
    List<PedidoId> buscarPedidosPorComanda(ComandaId comandaId);
    void atualizarStatus(Comanda comanda);

    void atualizarValorComanda(Comanda comanda);
}
