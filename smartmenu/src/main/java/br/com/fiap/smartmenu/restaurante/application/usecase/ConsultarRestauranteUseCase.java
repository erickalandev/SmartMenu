package br.com.fiap.smartmenu.restaurante.application.usecase;

import br.com.fiap.smartmenu.restaurante.domain.mesa.StatusMesa;
import br.com.fiap.smartmenu.restaurante.domain.restaurante.Restaurante;
import br.com.fiap.smartmenu.restaurante.domain.restaurante.RestauranteRepository;

public class ConsultarRestauranteUseCase {

    private final RestauranteRepository restauranteRepository;

    public ConsultarRestauranteUseCase(RestauranteRepository restauranteRepository) {
        this.restauranteRepository = restauranteRepository;
    }

    public Restaurante buscarTodasMesasPorStatus(StatusMesa status) {
        return restauranteRepository.buscarTodasMesasPorStatus(status);
    }

    public Restaurante buscarPedidosPorNumeroMesa(Integer numeroMesa) {
        return restauranteRepository.buscarPedidosPorNumeroMesa(numeroMesa);
    }
}
