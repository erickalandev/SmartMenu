package br.com.fiap.smartmenu.infrastructure.controller;

import br.com.fiap.smartmenu.pedidos.application.dto.CriarPedidoDTO;
import br.com.fiap.smartmenu.pedidos.application.usecase.CriarPedidoUseCase;
import br.com.fiap.smartmenu.pedidos.application.usecase.EntregarPedidoUseCase;
import br.com.fiap.smartmenu.pedidos.application.usecase.FinalizarPedidoUseCase;
import br.com.fiap.smartmenu.pedidos.domain.Pedido;
import br.com.fiap.smartmenu.pedidos.domain.PedidoId;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/v1/pedido")
public class PedidoController {

    private final CriarPedidoUseCase criarPedidoUseCase;
    private final FinalizarPedidoUseCase finalizarPedidoUseCase;
    private final EntregarPedidoUseCase entregarPedidoUseCase;

    public PedidoController(CriarPedidoUseCase criarPedidoUseCase, FinalizarPedidoUseCase finalizarPedidoUseCase, EntregarPedidoUseCase entregarPedidoUseCase) {
        this.criarPedidoUseCase = criarPedidoUseCase;
        this.finalizarPedidoUseCase = finalizarPedidoUseCase;
        this.entregarPedidoUseCase = entregarPedidoUseCase;
    }

    @PostMapping("/criar")
    public ResponseEntity<String> criarPedido(@RequestBody CriarPedidoDTO pedidoCriado) {
        Pedido pedido = criarPedidoUseCase.executar(pedidoCriado);
        return ResponseEntity.status(HttpStatus.CREATED).body("Pedido criado com sucesso.");
    }

    @PostMapping("/finalizar")
    public ResponseEntity<String> finalizarPedido(@RequestParam String pedidoId) {
        finalizarPedidoUseCase.executar(new PedidoId(UUID.fromString(pedidoId)));
        return ResponseEntity.ok("Pedido finalizado com sucesso.");
    }

    @PostMapping("/entregar")
    public ResponseEntity<String> entregarPedido(@RequestParam String pedidoId) {
        entregarPedidoUseCase.executar(new PedidoId(UUID.fromString(pedidoId)));
        return ResponseEntity.ok("Pedido entregue com sucesso.");
    }
}
