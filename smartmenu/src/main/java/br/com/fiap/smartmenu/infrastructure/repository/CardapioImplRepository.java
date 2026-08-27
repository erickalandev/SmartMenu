package br.com.fiap.smartmenu.infrastructure.repository;

import br.com.fiap.smartmenu.restaurante.domain.cardapio.Cardapio;
import br.com.fiap.smartmenu.restaurante.domain.cardapio.CardapioRepository;
import br.com.fiap.smartmenu.restaurante.domain.cardapio.ItemCardapio;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;

@Repository
public class CardapioImplRepository implements CardapioRepository {

    private final JdbcTemplate jdbcTemplate;
    private static final Logger log = LoggerFactory.getLogger(CardapioImplRepository.class);

    public CardapioImplRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public Cardapio buscarCardapio() {
        try {
            String sql = """
                    SELECT
                        id,
                        nome,
                        preco,
                        disponivel
                    FROM item_cardapio
                    """;
            List<ItemCardapio> itens = jdbcTemplate.query(sql, itemCardapioRowMapper());
            return new Cardapio(new HashSet<>(itens));
        } catch (Exception e) {
            log.error("Erro ao buscar cardápio: {}", e.getMessage(), e);
            throw new RuntimeException("Erro ao buscar cardápio", e);
        }
    }

    @Override
    @Transactional
    public void salvarTodos(List<ItemCardapio> itens) {
        try {
            String sql = """
            INSERT INTO item_cardapio (
               nome, 
               preco, 
               disponivel
            )
            VALUES (?, ?, ?)
            """;

            List<Object[]> batch = itens.stream()
                    .map(item -> new Object[]{item.getNome(), item.getPreco(), item.isDisponivel()})
                    .toList();

            jdbcTemplate.batchUpdate(sql, batch);
        } catch (Exception e) {
            log.error("Erro ao salvar itens do cardápio: {}", e.getMessage(), e);
            throw new RuntimeException("Erro ao salvar itens do cardápio", e);
        }
    }

    private RowMapper<ItemCardapio> itemCardapioRowMapper() {
        return ((rs, rowNum) -> new ItemCardapio(
                rs.getLong("id"),
                rs.getString("nome"),
                rs.getBigDecimal("preco"),
                rs.getBoolean("disponivel")
        ));
    }
}