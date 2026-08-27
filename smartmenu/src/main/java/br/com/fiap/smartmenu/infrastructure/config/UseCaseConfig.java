package br.com.fiap.smartmenu.infrastructure.config;

import br.com.fiap.smartmenu.atendimento.application.usecase.AbrirComandaUseCase;
import br.com.fiap.smartmenu.atendimento.application.usecase.ConsultarFaturamentoUseCase;
import br.com.fiap.smartmenu.atendimento.application.usecase.FecharComandaUseCase;
import br.com.fiap.smartmenu.atendimento.domain.ComandaRepository;
import br.com.fiap.smartmenu.gerenciamento.application.usecase.AutenticarGerenteUseCase;
import br.com.fiap.smartmenu.gerenciamento.application.usecase.CriarGerenteUseCase;
import br.com.fiap.smartmenu.gerenciamento.domain.CriptografiaSenha;
import br.com.fiap.smartmenu.gerenciamento.domain.GerenteRepository;
import br.com.fiap.smartmenu.pedidos.application.usecase.CriarPedidoUseCase;
import br.com.fiap.smartmenu.pedidos.application.usecase.EntregarPedidoUseCase;
import br.com.fiap.smartmenu.pedidos.application.usecase.FinalizarPedidoUseCase;
import br.com.fiap.smartmenu.pedidos.domain.PedidoRepository;
import br.com.fiap.smartmenu.restaurante.application.usecase.CadastrarItemCardapioUseCase;
import br.com.fiap.smartmenu.restaurante.application.usecase.CadastrarMesaUseCase;
import br.com.fiap.smartmenu.restaurante.application.usecase.ConsultarCardapioUseCase;
import br.com.fiap.smartmenu.restaurante.application.usecase.ConsultarRestauranteUseCase;
import br.com.fiap.smartmenu.restaurante.domain.cardapio.CardapioRepository;
import br.com.fiap.smartmenu.restaurante.domain.mesa.MesaRepository;
import br.com.fiap.smartmenu.restaurante.domain.restaurante.RestauranteRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UseCaseConfig {

    @Bean
    public AutenticarGerenteUseCase autenticarGerenteUseCase(GerenteRepository gerenteRepository, CriptografiaSenha criptografiaSenha) {
        return new AutenticarGerenteUseCase(gerenteRepository, criptografiaSenha);
    }

    @Bean
    public ConsultarCardapioUseCase consultarCardapioUseCase(CardapioRepository cardapioRepository) {
        return new ConsultarCardapioUseCase(cardapioRepository);
    }

    @Bean
    public CadastrarItemCardapioUseCase cadastrarItemCardapioUseCase(CardapioRepository cardapioRepository) {
        return new CadastrarItemCardapioUseCase(cardapioRepository);
    }

    @Bean
    public AbrirComandaUseCase abrirComandaUseCase(ComandaRepository comandaRepository,
                                                   MesaRepository mesaRepository) {
        return new AbrirComandaUseCase(comandaRepository, mesaRepository);
    }

    @Bean
    public FecharComandaUseCase fecharComandaUseCase(ComandaRepository comandaRepository,
                                                     MesaRepository mesaRepository) {
        return new FecharComandaUseCase(comandaRepository, mesaRepository);
    }

    @Bean
    public ConsultarFaturamentoUseCase consultarFaturamentoUseCase(ComandaRepository comandaRepository) {
        return new ConsultarFaturamentoUseCase(comandaRepository);
    }

    @Bean
    public CriarPedidoUseCase criarPedidoUseCase(
            PedidoRepository pedidoRepository,
            MesaRepository mesaRepository,
            ComandaRepository comandaRepository) {
        return new CriarPedidoUseCase(pedidoRepository, mesaRepository, comandaRepository);
    }

    @Bean
    public FinalizarPedidoUseCase finalizarPedidoUseCase(PedidoRepository pedidoRepository) {
        return new FinalizarPedidoUseCase(pedidoRepository);
    }

    @Bean
    public EntregarPedidoUseCase entregarPedidoUseCase(PedidoRepository pedidoRepository) {
        return new EntregarPedidoUseCase(pedidoRepository);
    }

    @Bean
    public ConsultarRestauranteUseCase consultarRestauranteUseCase(RestauranteRepository restauranteRepository) {
        return new ConsultarRestauranteUseCase(restauranteRepository);
    }

    @Bean
    public CriarGerenteUseCase criarGerenteUseCase(GerenteRepository gerenteRepository, CriptografiaSenha criptografiaSenha) {
        return new CriarGerenteUseCase(gerenteRepository, criptografiaSenha);
    }

    @Bean
    public CadastrarMesaUseCase cadastrarMesaUseCase(MesaRepository mesaRepository) {
        return new CadastrarMesaUseCase(mesaRepository);
    }
}
