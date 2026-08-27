package br.com.fiap.smartmenu.infrastructure.controller;

import br.com.fiap.smartmenu.infrastructure.request.ListaMesasRequest;
import br.com.fiap.smartmenu.restaurante.application.usecase.CadastrarMesaUseCase;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/v1/mesas")
public class MesaController {

    private final CadastrarMesaUseCase cadastrarMesaUseCase;

    public MesaController(CadastrarMesaUseCase cadastrarMesaUseCase) {
        this.cadastrarMesaUseCase = cadastrarMesaUseCase;
    }

    @PostMapping("/cadastrar")
    public ResponseEntity<Void> cadastraMesas(@RequestBody ListaMesasRequest mesas) {
        cadastrarMesaUseCase.executar(mesas.numeroMesa());
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}
