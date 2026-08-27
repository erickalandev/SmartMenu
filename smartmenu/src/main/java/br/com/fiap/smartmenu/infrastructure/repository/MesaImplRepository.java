package br.com.fiap.smartmenu.infrastructure.repository;

import br.com.fiap.smartmenu.atendimento.domain.ComandaId;
import br.com.fiap.smartmenu.restaurante.domain.mesa.Mesa;
import br.com.fiap.smartmenu.restaurante.domain.mesa.MesaRepository;
import br.com.fiap.smartmenu.restaurante.domain.mesa.StatusMesa;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

@Repository
public class MesaImplRepository implements MesaRepository {

    private static final Logger log = LoggerFactory.getLogger(MesaImplRepository.class);
    private final JdbcTemplate jdbcTemplate;

    public MesaImplRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    @Transactional
    public void salvarTodos(List<Mesa> mesas) {
        try {
            String sql = """
                INSERT INTO mesa (numero, status, comandaAtiva)
                VALUES (?, ?, ?)
                """;
            List<Object[]> batch = mesas.stream()
                    .map(mesa -> new Object[]{mesa.getNumero(), mesa.getStatus().name(), mesa.getComandaAtiva()})
                    .toList();
            jdbcTemplate.batchUpdate(sql, batch);
        } catch (Exception e) {
            log.error("Erro ao salvar mesas: {}", e.getMessage(), e);
            throw new RuntimeException("Erro ao salvar mesas: " + e.getMessage(), e);
        }
    }

    @Override
    public Optional<Mesa> buscarPorNumero(Integer numero) {
        try {
            String sql = """
                SELECT
                    numero,
                    status,
                    comandaAtiva
                FROM mesa
                WHERE numero = ?
                """;
            List<Mesa> mesas = jdbcTemplate.query(sql, mesaRowMapper(), numero);

            return mesas.stream().findFirst();
        } catch (Exception e) {
            log.error("Erro ao buscar mesa por número {}: [causa]: {}", numero, e.getMessage(), e);
            throw new RuntimeException("Erro ao buscar mesa por número: " + e.getMessage(), e);
        }
    }

    @Override
    @Transactional
    public void atualizarOcupacao(Mesa mesa) {
        try {
            String sql = """
                UPDATE mesa
                SET status = ?, comandaAtiva = ?
                WHERE numero = ?
                """;
            jdbcTemplate.update(sql,
                    mesa.getStatus().name(),
                    mesa.getComandaAtiva() != null ? mesa.getComandaAtiva().id().toString() : null,
                    mesa.getNumero());
        } catch (Exception e) {
            log.error("Erro ao atualizar ocupação da mesa {}: [causa]: {}", mesa.getNumero(), e.getMessage(), e);
            throw new RuntimeException("Erro ao atualizar ocupação da mesa: " + e.getMessage(), e);
        }
    }

    @Override
    public Set<Mesa> buscarTodasMesasPorStatus(StatusMesa status) {
        try {
            String sql = """
                SELECT
                    numero,
                    status,
                    comandaAtiva
                FROM mesa
                WHERE status = ?
                """;
            return Set.copyOf(jdbcTemplate.query(sql, mesaRowMapper(), status.name()));
        } catch (Exception e) {
            log.error("Erro ao buscar mesas por status {}: [causa]: {}", status, e.getMessage(), e);
            throw new RuntimeException("Erro ao buscar mesas por status: " + e.getMessage(), e);
        }
    }

    @Override
    public Optional<Mesa> buscarMesaPorNumeroMesaEStatus(Integer numeroMesa, StatusMesa status) {
        try {
            String sql = """
                SELECT *
                FROM mesa
                WHERE numero = ? AND status = ?
                """;
            return jdbcTemplate.query(sql, mesaRowMapper(), numeroMesa, status.name()).stream().findFirst();
        } catch (Exception e) {
            log.error("Erro ao buscar comanda ativa para a mesa {} com status {}: [causa]: {}", numeroMesa, status, e.getMessage(), e);
            throw new RuntimeException("Erro ao buscar comanda ativa para a mesa: " + e.getMessage(), e);
        }

    }

    private RowMapper<Mesa> mesaRowMapper() {
        return ((rs, rowNum) -> new Mesa(
            rs.getInt("numero"),
            StatusMesa.valueOf(rs.getString("status")),
            rs.getString("comandaAtiva") != null ?
                    new ComandaId(UUID.fromString( rs.getString("comandaAtiva"))) :
                    null
        ));
    }
}
