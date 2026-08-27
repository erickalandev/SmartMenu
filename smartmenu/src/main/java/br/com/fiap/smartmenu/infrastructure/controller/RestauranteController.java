package br.com.fiap.smartmenu.infrastructure.controller;

import br.com.fiap.smartmenu.infrastructure.response.RestauranteMesasDTO;
import br.com.fiap.smartmenu.infrastructure.response.RestaurantePedidoDTO;
import br.com.fiap.smartmenu.restaurante.application.usecase.ConsultarRestauranteUseCase;
import br.com.fiap.smartmenu.restaurante.domain.mesa.StatusMesa;
import br.com.fiap.smartmenu.restaurante.domain.restaurante.Restaurante;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/restaurante")
public class RestauranteController {

    private final ConsultarRestauranteUseCase consultarRestauranteUseCase;

    public RestauranteController(ConsultarRestauranteUseCase consultarRestauranteUseCase) {
        this.consultarRestauranteUseCase = consultarRestauranteUseCase;
    }

    @GetMapping("/consultar-mesas")
    public ResponseEntity<RestauranteMesasDTO> consultarRestaurante(@RequestParam StatusMesa status) {
        RestauranteMesasDTO dto = new RestauranteMesasDTO(consultarRestauranteUseCase.buscarTodasMesasPorStatus(status).getMesas());
        return ResponseEntity.ok(dto);
    }

    @GetMapping("/consultar-pedidos")
    public ResponseEntity<RestaurantePedidoDTO> consultarPedidosPorNumeroMesa(@RequestParam Integer numeroMesa) {
        RestaurantePedidoDTO dto = new RestaurantePedidoDTO(consultarRestauranteUseCase.buscarPedidosPorNumeroMesa(numeroMesa).getPedidos());
        return ResponseEntity.ok(dto);
    }
}
