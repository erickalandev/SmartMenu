package br.com.fiap.smartmenu.infrastructure.repository;

import br.com.fiap.smartmenu.pedidos.domain.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Repository
public class PedidoImplRepository implements PedidoRepository {

    private final JdbcTemplate jdbcTemplate;
    private static final Logger log = LoggerFactory.getLogger(PedidoImplRepository.class);

    public PedidoImplRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    @Transactional
    public Pedido salvar(Pedido pedido) {
        try {
            String sql = """
                INSERT INTO pedido (
                    id,
                    status)
                VALUES (?, ?)
                """;
            jdbcTemplate.update(sql,
                    pedido.getId().id().toString(),
                    pedido.getStatus().name());
            return pedido;
        } catch (Exception e) {
            log.error("Erro ao salvar pedido {}: {}", pedido.getId(), e.getMessage(), e);
            throw new RuntimeException("Erro ao salvar pedido: " + e.getMessage(), e);
        }
    }

    @Override
    @Transactional
    public void salvarItensPedido(PedidoId pedidoId, List<ItemPedido> itens) {
        try {
            String  sql = """        
                INSERT INTO item_pedido (
                    pedidoId,
                    nome,
                    quantidade,
                    precoUnitario)
                VALUES (?, ?, ?, ?)
                """;
            List<Object[]> batch = itens.stream()
                    .map(item -> new Object[]{
                            pedidoId.id().toString(),
                            item.getNome(),
                            item.getQuantidade(),
                            item.getPrecoUnitario()
                    })
                    .toList();
            jdbcTemplate.batchUpdate(sql, batch);
        } catch (Exception e) {
            log.error("Erro ao salvar itens do pedido: {}", e.getMessage(), e);
            throw new RuntimeException("Erro ao salvar itens do pedido: " + e.getMessage(), e);
        }
    }

    public Map<PedidoId, List<ItemPedido>> buscarItensPorListaPedidoId(List<PedidoId> pedidoIds) {
        try {
            if (pedidoIds.isEmpty()) {
                return new HashMap<>();
            }
            String inSql = pedidoIds.stream()
                    .map(pedidoId -> "?")
                    .collect(Collectors.joining(","));
            String sql = """
                    SELECT
                    ip.pedidoId,
                    ip.id AS itemPedidoId,
                    ip.nome,
                    ip.quantidade,
                    ip.precoUnitario
                FROM item_pedido ip
                WHERE ip.pedidoId IN ({})
                """.replace("{}", inSql);
            return jdbcTemplate.query(sql,
                                      itensPedidoResultSetExtractor(),
                                      pedidoIds.stream().map(pedidoId -> pedidoId.id().toString()).toArray());
        } catch (Exception e) {
            log.error("Erro ao buscar itens de pedidos: {}", e.getMessage(), e);
            throw new RuntimeException("Erro ao buscar itens de pedidos: " + e.getMessage(), e);
        }
    }

    @Override
    public Optional<Pedido> buscarPorId(PedidoId pedidoId) {
        try {
            String sql = """
                SELECT
                    p.id AS pedidoId,
                    p.status
                FROM pedido p
                WHERE p.id = ?
                """;
            return jdbcTemplate.query(sql, pedidoResultSetExtractor(), pedidoId.id().toString());
        } catch (Exception e) {
            log.error("Erro ao buscar pedido por ID {}: {}", pedidoId.id().toString(), e.getMessage(), e);
            throw new RuntimeException("Erro ao buscar pedido por ID: " + e.getMessage(), e);
        }
    }

    @Override
    @Transactional
    public void atualizarStatus(Pedido pedido) {
        try {
            String sql = """
                UPDATE pedido
                SET status = ?
                WHERE id = ?
                """;
            jdbcTemplate.update(sql, pedido.getStatus().name(), pedido.getId().id().toString());
        } catch (Exception e) {
            log.error("Erro ao atualizar status do pedido {}: {}", pedido.getId().id().toString(), e.getMessage(), e);
            throw new RuntimeException("Erro ao atualizar status do pedido: " + e.getMessage(), e);
        }
    }

    private ResultSetExtractor<Optional<Pedido>> pedidoResultSetExtractor() {
        return rs -> {
            if (rs.next()) {
                PedidoId pedidoId = new PedidoId(UUID.fromString(rs.getString("pedidoId")));
                StatusPedido status = StatusPedido.valueOf(rs.getString("status"));
                return Optional.of(new Pedido(pedidoId, status));
            }
            return Optional.empty();
        };
    }

    private ResultSetExtractor<Map<PedidoId, List<ItemPedido>>> itensPedidoResultSetExtractor() {
        return rs -> {
            Map<PedidoId, List<ItemPedido>> itensPorPedido = new HashMap<>();
            while (rs.next()) {
                PedidoId pedidoId = new PedidoId(UUID.fromString(rs.getString("pedidoId")));
                ItemPedido item = new ItemPedido(
                        rs.getLong("itemPedidoId"),
                        rs.getString("nome"),
                        rs.getInt("quantidade"),
                        rs.getBigDecimal("precoUnitario")
                );
                itensPorPedido.computeIfAbsent(pedidoId, k -> new ArrayList<>()).add(item);
            }
            return itensPorPedido;
        };
    }

}
