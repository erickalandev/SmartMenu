package br.com.fiap.smartmenu.restaurante.domain.restaurante;

import br.com.fiap.smartmenu.restaurante.domain.mesa.StatusMesa;

public interface RestauranteRepository {
    Restaurante buscarTodasMesasPorStatus(StatusMesa status);
    Restaurante buscarPedidosPorNumeroMesa(Integer numeroMesa);
}
