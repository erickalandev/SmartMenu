package br.com.fiap.smartmenu.infrastructure.repository;

import br.com.fiap.smartmenu.gerenciamento.domain.Gerente;
import br.com.fiap.smartmenu.gerenciamento.domain.GerenteId;
import br.com.fiap.smartmenu.gerenciamento.domain.GerenteRepository;
import br.com.fiap.smartmenu.gerenciamento.domain.PerfilGerente;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@Repository
public class GerenteImplRepository implements GerenteRepository {

    private final JdbcTemplate jdbcTemplate;
    private static final Logger log = LoggerFactory.getLogger(GerenteImplRepository.class);

    public GerenteImplRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    @Transactional
    public Gerente salvar(Gerente gerente) {
        try {
            String sql = """
                INSERT INTO gerente (
                     id,
                     nome,
                     email,
                     senha,
                     perfil)
                VALUES (?, ?, ?, ?, ?)
                """;
            jdbcTemplate.update(sql,
                    gerente.getId().id().toString(),
                    gerente.getNome(),
                    gerente.getEmail(),
                    gerente.getSenha(),
                    gerente.getPerfil().name()
            );
            return gerente;
        } catch (Exception e) {
            log.error("Erro ao salvar gerente {}: {}", gerente.getId().id(), e.getMessage(), e);
            throw new RuntimeException("Erro ao salvar gerente: " + e.getMessage(), e);
        }
    }

    @Override
    public Boolean existeGerenteCadastrado() {
        try {
            String sql = "SELECT COUNT(*) FROM gerente";
            Integer count = jdbcTemplate.queryForObject(sql, Integer.class);
            return count != null && count > 0;
        } catch (Exception e) {
            log.error("Erro ao verificar existência de gerente: {}", e.getMessage(), e);
            throw new RuntimeException("Erro ao verificar existência de gerente: " + e.getMessage(), e);
        }
    }

    @Override
    public Optional<Gerente> buscarPorEmail(String email) {
        try {
            String sql = """
                SELECT
                    id,
                    nome,
                    email,
                    senha,
                    perfil
                FROM gerente
                WHERE email = ?
                """;
            return jdbcTemplate.query(sql, gerenteRowMapper(), email)
                    .stream()
                    .findFirst();
        } catch (Exception e) {
            log.error("Erro ao buscar gerente por email {}: {}", email, e.getMessage(), e);
            throw new RuntimeException("Erro ao buscar gerente por email: " + e.getMessage(), e);
        }
    }

    @Override
    public Optional<Gerente> buscarPorEmailMaster(String email) {
        try {
            String sql = """
                SELECT
                    id,
                    nome,
                    email,
                    senha,
                    perfil
                FROM gerente
                WHERE email = ? AND perfil = 'MASTER'
                """;
            return jdbcTemplate.query(sql, gerenteRowMapper(), email)
                    .stream()
                    .findFirst();
        } catch (Exception e) {
            log.error("Erro ao buscar gerente por email master {}: {}", email, e.getMessage(), e);
            throw new RuntimeException("Erro ao buscar gerente por email master: " + e.getMessage(), e);
        }
    }

    private RowMapper<Gerente> gerenteRowMapper() {
        return ((rs, rowNum) -> new Gerente(
                new GerenteId(UUID.fromString(rs.getString("id"))),
                rs.getString("nome"),
                rs.getString("email"),
                rs.getString("senha"),
                PerfilGerente.valueOf(rs.getString("perfil"))
        ));
    }
}
