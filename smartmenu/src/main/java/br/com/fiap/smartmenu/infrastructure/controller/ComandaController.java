package br.com.fiap.smartmenu.infrastructure.controller;

import br.com.fiap.smartmenu.atendimento.application.dto.FaturamentoResponseDTO;
import br.com.fiap.smartmenu.atendimento.application.usecase.AbrirComandaUseCase;
import br.com.fiap.smartmenu.atendimento.application.usecase.ConsultarFaturamentoUseCase;
import br.com.fiap.smartmenu.atendimento.application.usecase.FecharComandaUseCase;
import jakarta.annotation.Nullable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@RestController
@RequestMapping("/v1/comanda")
public class ComandaController {

    private final AbrirComandaUseCase abrirComandaUseCase;
    private final FecharComandaUseCase fecharComandaUseCase;
    private final ConsultarFaturamentoUseCase consultarFaturamentoUseCase;

    public ComandaController(AbrirComandaUseCase abrirComandaUseCase, FecharComandaUseCase fecharComandaUseCase, ConsultarFaturamentoUseCase consultarFaturamentoUseCase) {
        this.abrirComandaUseCase = abrirComandaUseCase;
        this.fecharComandaUseCase = fecharComandaUseCase;
        this.consultarFaturamentoUseCase = consultarFaturamentoUseCase;
    }

    @PostMapping("/abrir")
    public ResponseEntity<String> abrirComanda(@RequestParam Integer numeroMesa) {
        abrirComandaUseCase.executar(numeroMesa);
        return ResponseEntity.ok("Comanda aberta com sucesso.");
    }

    @PostMapping("/fechar")
    public ResponseEntity<String> fecharComanda(@RequestParam Integer numeroMesa) {
        fecharComandaUseCase.executar(numeroMesa);
        return ResponseEntity.ok("Comanda fechada com sucesso.");
    }

    @GetMapping("/faturamento")
    public ResponseEntity<FaturamentoResponseDTO> consultarFaturamento(@RequestParam LocalDate dataInicio, @RequestParam @Nullable LocalDate dataFim) {
        return ResponseEntity.ok(consultarFaturamentoUseCase.executar(dataInicio, dataFim));
    }
}
