package br.com.fiap.smartmenu.infrastructure.repository;

import br.com.fiap.smartmenu.atendimento.domain.ComandaId;
import br.com.fiap.smartmenu.atendimento.domain.ComandaRepository;
import br.com.fiap.smartmenu.pedidos.domain.ItemPedido;
import br.com.fiap.smartmenu.pedidos.domain.PedidoId;
import br.com.fiap.smartmenu.restaurante.domain.cardapio.CardapioRepository;
import br.com.fiap.smartmenu.restaurante.domain.mesa.Mesa;
import br.com.fiap.smartmenu.restaurante.domain.mesa.MesaRepository;
import br.com.fiap.smartmenu.restaurante.domain.mesa.StatusMesa;
import br.com.fiap.smartmenu.restaurante.domain.restaurante.Restaurante;
import br.com.fiap.smartmenu.restaurante.domain.restaurante.RestauranteRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class RestauranteImplRepository implements RestauranteRepository {

    private final MesaRepository mesaRepository;
    private final ComandaRepository comandaRepository;
    private final PedidoImplRepository pedidoRepository;

    private static final Logger log = LoggerFactory.getLogger(RestauranteImplRepository.class);

    public RestauranteImplRepository(MesaRepository mesaRepository, ComandaRepository comandaRepository, PedidoImplRepository pedidoRepository) {
        this.mesaRepository = mesaRepository;
        this.comandaRepository = comandaRepository;
        this.pedidoRepository = pedidoRepository;
    }

    @Override
    public Restaurante  buscarTodasMesasPorStatus(StatusMesa statusMesa) {
        try {
            return new Restaurante(mesaRepository.buscarTodasMesasPorStatus(statusMesa));
        } catch (Exception e) {
            log.error("Erro ao buscar mesas por status {}: {}", statusMesa, e.getMessage(), e);
            throw new RuntimeException("Erro ao buscar mesas por status: " + e.getMessage(), e);
        }
    }

    @Override
    public Restaurante buscarPedidosPorNumeroMesa(Integer numeroMesa) {
        try {
            //numero da mesa deve retornar a comanda q deve retorna o pedido que deve retorna o item pedido
            Optional<ComandaId> comandaId = mesaRepository.buscarMesaPorNumeroMesaEStatus(numeroMesa, StatusMesa.OCUPADA)
                    .stream()
                    .map(Mesa::getComandaAtiva)
                    .findFirst();

            List<PedidoId> pedidosIds = comandaRepository.buscarPedidosPorComanda(comandaId.orElseThrow(() -> new RuntimeException("Comanda não encontrada para a mesa: " + numeroMesa)));

            return new Restaurante(pedidoRepository.buscarItensPorListaPedidoId(pedidosIds));
        } catch (Exception e) {
            log.error("Erro ao buscar pedidos pela mesa {}: {}", numeroMesa, e.getMessage(), e);
            throw new RuntimeException("Erro ao buscar pedidos pela mesa: " + e.getMessage(), e);
        }
    }
}
