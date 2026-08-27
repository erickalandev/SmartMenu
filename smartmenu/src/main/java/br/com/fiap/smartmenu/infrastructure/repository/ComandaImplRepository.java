package br.com.fiap.smartmenu.infrastructure.repository;

import br.com.fiap.smartmenu.atendimento.domain.Comanda;
import br.com.fiap.smartmenu.atendimento.domain.ComandaId;
import br.com.fiap.smartmenu.atendimento.domain.ComandaRepository;
import br.com.fiap.smartmenu.atendimento.domain.StatusComanda;
import br.com.fiap.smartmenu.pedidos.domain.PedidoId;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.sql.Date;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class ComandaImplRepository implements ComandaRepository {

    private final JdbcTemplate jdbcTemplate;
    private final NamedParameterJdbcTemplate namedParameterJdbcTemplate;
    private static final Logger log = LoggerFactory.getLogger(ComandaImplRepository.class);

    public ComandaImplRepository(JdbcTemplate jdbcTemplate, NamedParameterJdbcTemplate namedParameterJdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
        this.namedParameterJdbcTemplate = namedParameterJdbcTemplate;
    }

    @Override
    @Transactional
    public Comanda salvar(Comanda comanda) {
        try {
            String sql = """
                INSERT INTO comanda (
                    id,
                    numeroMesa,
                    valorTotal,
                    status,
                    dataFechamento
                ) VALUES (?, ?, ?, ?, ?)
                """;
            jdbcTemplate.update(
                    sql,
                    comanda.getComandaId().id().toString(),
                    comanda.getNumeroMesa(),
                    comanda.getValorTotal(),
                    comanda.getStatus().name(),
                    comanda.getDataFechamento()
            );
            return comanda;
        } catch (Exception e) {
            log.error("Erro ao salvar comanda {}: {}", comanda.getComandaId().id(), e.getMessage(), e);
            throw new RuntimeException("Erro ao salvar comanda: " + e.getMessage(), e);
        }

    }

    @Override
    public Optional<Comanda> buscarPorId(ComandaId comandaId) {
        try {
            String sql = """
                    SELECT * FROM comanda
                    WHERE id = ?
                    """;
            List<Comanda> comandas = jdbcTemplate.query(sql, comandaRowMapper(), comandaId.id().toString());
            return comandas.stream().findFirst();
        } catch (Exception e) {
            log.error("Erro ao buscar comanda {}: {}", comandaId.id(), e.getMessage(), e);
            throw new RuntimeException("Erro ao buscar comanda: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Comanda> buscarComandasFechadasEntreDatas(LocalDate dataInicio, LocalDate dataFim) {
        try {
            String sql = dataFim == null
                    ? "SELECT * FROM comanda WHERE status = 'FECHADA' AND dataFechamento >= :dataInicio "
                    : "SELECT * FROM comanda WHERE status = 'FECHADA' AND dataFechamento BETWEEN :dataInicio AND :dataFim";
            MapSqlParameterSource parameters = new MapSqlParameterSource()
                    .addValue("dataInicio", dataInicio)
                    .addValue("dataFim", dataFim);
            return namedParameterJdbcTemplate.query(sql, parameters, comandaRowMapper());
        } catch (Exception e) {
            log.error("Erro ao buscar comandas fechadas entre datas {} e {} [causa]: {}", dataInicio, dataFim, e.getMessage(), e);
            throw new RuntimeException("Erro ao buscar comandas fechadas: " + e.getMessage(), e);
        }

    }

    @Override
    @Transactional
    public void vinculoComandaPedido(ComandaId comandaId, PedidoId pedidoId) {
        try {
            String sql = "INSERT INTO comanda_pedido (comandaId, pedidoId) VALUES (?, ?)";
            jdbcTemplate.update(sql, comandaId.id().toString(), pedidoId.id().toString());
        } catch (Exception e) {
            log.error("Erro ao vincular [comanda]: {} e [pedido]: {} [causa]: {}", comandaId.id(), pedidoId.id(), e.getMessage(), e);
            throw new RuntimeException("Erro ao vincular comanda e pedido: " + e.getMessage(), e);
        }
    }

    @Override
    public List<PedidoId> buscarPedidosPorComanda(ComandaId comandaId) {
        try {
            String sql = "SELECT pedidoId FROM comanda_pedido WHERE comandaId = ?";
            List<String> pedidoIds = jdbcTemplate.queryForList(sql, String.class, comandaId.id().toString());
            return pedidoIds.stream()
                    .map(id -> new PedidoId(UUID.fromString(id)))
                    .toList();
        } catch (Exception e) {
            log.error("Erro ao buscar pedidos da comanda {} [causa]: {}", comandaId.id(), e.getMessage(), e);
            throw new RuntimeException("Erro ao buscar pedidos da comanda: " + e.getMessage(), e);
        }
    }

    @Override
    @Transactional
    public void atualizarStatus(Comanda comanda) {
        try {
            String sql = """
                    UPDATE comanda
                    SET status = ?,
                        dataFechamento = ?
                    WHERE id = ?
                    """;
            jdbcTemplate.update(sql, comanda.getStatus().name(), comanda.getDataFechamento(), comanda.getComandaId().id().toString());
        } catch (Exception e) {
            log.error("Erro ao atualizar status da comanda {} [causa]: {}", comanda.getComandaId().id(), e.getMessage(), e);
            throw new RuntimeException("Erro ao atualizar status da comanda: " + e.getMessage(), e);
        }
    }

    @Override
    @Transactional
    public void atualizarValorComanda(Comanda comanda) {
        try {
            String sql = """
                UPDATE comanda
                SET valorTotal = ?
                WHERE id = ?
                """;
            jdbcTemplate.update(sql, comanda.getValorTotal(), comanda.getComandaId().id().toString());
        } catch (Exception e) {
            log.error("Erro ao atualizar valor da comanda: {} [causa]: {}", comanda.getComandaId().id(), e.getMessage(), e);
            throw new RuntimeException("Erro ao atualizar valor da comanda: " + e.getMessage(), e);
        }

    }

    private RowMapper<Comanda> comandaRowMapper() {

        return (rs, rowNum) ->
        {
            Date date = rs.getDate("dataFechamento");
            return new Comanda(
                    new ComandaId(UUID.fromString(rs.getString("id"))),
                    rs.getInt("numeroMesa"),
                    rs.getBigDecimal("valorTotal"),
                    StatusComanda.valueOf(rs.getString("status")),
                    date != null ? date.toLocalDate().atStartOfDay() : null
            );
        };
    }
}

