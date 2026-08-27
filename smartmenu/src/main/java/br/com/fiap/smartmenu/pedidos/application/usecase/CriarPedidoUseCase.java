package br.com.fiap.smartmenu.pedidos.application.usecase;

import br.com.fiap.smartmenu.atendimento.domain.Comanda;
import br.com.fiap.smartmenu.atendimento.domain.ComandaRepository;
import br.com.fiap.smartmenu.pedidos.application.dto.CriarPedidoDTO;
import br.com.fiap.smartmenu.pedidos.domain.Pedido;
import br.com.fiap.smartmenu.pedidos.domain.ItemPedido;
import br.com.fiap.smartmenu.pedidos.domain.PedidoRepository;
import br.com.fiap.smartmenu.pedidos.domain.PedidoId;
import br.com.fiap.smartmenu.restaurante.domain.mesa.Mesa;
import br.com.fiap.smartmenu.restaurante.domain.mesa.MesaRepository;
import br.com.fiap.smartmenu.shared.domain.exception.EntidadeNaoEncontradaException;

import java.util.List;

public class CriarPedidoUseCase {

    private final PedidoRepository pedidoRepository;
    private final MesaRepository mesaRepository;
    private final ComandaRepository comandaRepository;

    public CriarPedidoUseCase(PedidoRepository pedidoRepository, MesaRepository mesaRepository, ComandaRepository comandaRepository) {
        this.pedidoRepository = pedidoRepository;
        this.mesaRepository = mesaRepository;
        this.comandaRepository = comandaRepository;
    }

    public Pedido executar(CriarPedidoDTO dto) {

        Mesa mesa = mesaRepository.buscarPorNumero(dto.numeroMesa())
                .orElseThrow(() -> new EntidadeNaoEncontradaException("Mesa não encontrada"));

        Comanda comanda = comandaRepository.buscarPorId(mesa.getComandaAtiva())
                .orElseThrow(() -> new EntidadeNaoEncontradaException("Comanda não encontrada"));

        List<ItemPedido> itens = dto.itens()
                .stream()
                .map(item -> new ItemPedido(
                        item.itemCardapioId(),
                        item.nome(),
                        item.quantidade(),
                        item.preco()
                ))
                .toList();

        Pedido pedido = new Pedido(PedidoId.gerarId(), itens);

        pedidoRepository.salvar(pedido);

        pedidoRepository.salvarItensPedido(pedido.getId(), itens);

        comanda.adicionarPedido(pedido.getId(), pedido.calcularValorTotal());
        comandaRepository.atualizarValorComanda(comanda);

        comandaRepository.vinculoComandaPedido(comanda.getComandaId(), pedido.getId());
        return pedido;
    }
}
