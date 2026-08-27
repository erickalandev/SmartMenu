package br.com.fiap.smartmenu.infrastructure.controller;

import br.com.fiap.smartmenu.gerenciamento.application.dto.CriarGerenteDTO;
import br.com.fiap.smartmenu.gerenciamento.application.dto.LoginGerenteDTO;
import br.com.fiap.smartmenu.gerenciamento.application.usecase.AutenticarGerenteUseCase;
import br.com.fiap.smartmenu.gerenciamento.application.usecase.CriarGerenteUseCase;
import br.com.fiap.smartmenu.gerenciamento.domain.Gerente;
import br.com.fiap.smartmenu.infrastructure.service.JwtService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/autenticacao")
public class GerenteController {

    private final AutenticarGerenteUseCase autenticarGerenteUseCase;
    private final CriarGerenteUseCase criarGerenteUseCase;
    private final JwtService jwtService;

    public GerenteController(AutenticarGerenteUseCase autenticarGerenteUseCase, CriarGerenteUseCase criarGerenteUseCase, JwtService jwtService) {
        this.autenticarGerenteUseCase = autenticarGerenteUseCase;
        this.criarGerenteUseCase = criarGerenteUseCase;
        this.jwtService = jwtService;
    }

    @PostMapping("/criar")
    public ResponseEntity<String> criarGerente(@RequestBody CriarGerenteDTO request, @RequestHeader(required = false) String email) {
        criarGerenteUseCase.executar(request, email);
        return ResponseEntity.status(HttpStatus.CREATED).body("Gerente criado com sucesso.");
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginGerenteDTO request) {
        Gerente gerente = autenticarGerenteUseCase.executar(request);
        String token = jwtService.gerarToken(gerente);
        return ResponseEntity.ok(token);
    }
}
