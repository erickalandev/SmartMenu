package br.com.fiap.smartmenu.gerenciamento.application.usecase;

import br.com.fiap.smartmenu.gerenciamento.application.dto.LoginGerenteDTO;
import br.com.fiap.smartmenu.gerenciamento.domain.CriptografiaSenha;
import br.com.fiap.smartmenu.gerenciamento.domain.Gerente;
import br.com.fiap.smartmenu.gerenciamento.domain.GerenteRepository;
import br.com.fiap.smartmenu.shared.domain.exception.EntidadeNaoEncontradaException;
import br.com.fiap.smartmenu.shared.domain.exception.RegraNegocioException;

public class AutenticarGerenteUseCase {

    private final GerenteRepository gerenteRepository;
    private final CriptografiaSenha criptografiaSenha;

    public AutenticarGerenteUseCase(GerenteRepository gerenteRepository, CriptografiaSenha criptografiaSenha) {
        this.gerenteRepository = gerenteRepository;
        this.criptografiaSenha = criptografiaSenha;
    }

    public Gerente executar(LoginGerenteDTO loginGerenteDTO) {

        Gerente gerente = gerenteRepository.buscarPorEmail(loginGerenteDTO.email())
                                            .orElseThrow(() -> new EntidadeNaoEncontradaException("Email ou senha incorreto."));
        if(!criptografiaSenha.validar(loginGerenteDTO.senha(), gerente.getSenha())) {
            throw new RegraNegocioException("Email ou senha incorreto.");
        }
        return gerente;
    }
}
