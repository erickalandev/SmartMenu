package br.com.fiap.smartmenu.infrastructure.controller;

import br.com.fiap.smartmenu.infrastructure.response.ConsultarCardapioResponse;
import br.com.fiap.smartmenu.restaurante.application.dto.CadastrarItemCardapioDTO;
import br.com.fiap.smartmenu.restaurante.application.usecase.CadastrarItemCardapioUseCase;
import br.com.fiap.smartmenu.restaurante.application.usecase.ConsultarCardapioUseCase;
import br.com.fiap.smartmenu.restaurante.domain.cardapio.Cardapio;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/v1/cardapio")
public class CardapioController {

    private final ConsultarCardapioUseCase consultarCardapioUseCase;
    private final CadastrarItemCardapioUseCase cadastrarItemCardapioUseCase;

    public CardapioController(ConsultarCardapioUseCase consultarCardapioUseCase, CadastrarItemCardapioUseCase cadastrarItemCardapioUseCase) {
        this.consultarCardapioUseCase = consultarCardapioUseCase;
        this.cadastrarItemCardapioUseCase = cadastrarItemCardapioUseCase;
    }

    @GetMapping("/consultar")
    public ResponseEntity<Cardapio> consultarCardapio() {
        Cardapio cardapio = consultarCardapioUseCase.executar();
        return ResponseEntity.ok(cardapio);
    }

    @PostMapping("/cadastrar")
    public ResponseEntity<String> cadastrarCardapio(@RequestBody List<CadastrarItemCardapioDTO> cadastrarItemCardapioDTO) {
        cadastrarItemCardapioUseCase.executar(cadastrarItemCardapioDTO);
        return ResponseEntity.status(201).body("Itens cadastrados com sucesso.");
    }

}
