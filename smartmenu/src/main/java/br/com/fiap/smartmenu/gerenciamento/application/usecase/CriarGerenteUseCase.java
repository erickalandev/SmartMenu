package br.com.fiap.smartmenu.gerenciamento.application.usecase;

import br.com.fiap.smartmenu.gerenciamento.application.dto.CriarGerenteDTO;
import br.com.fiap.smartmenu.gerenciamento.domain.*;
import br.com.fiap.smartmenu.shared.domain.exception.RegraNegocioException;

import java.util.Optional;

public class CriarGerenteUseCase {

    private final GerenteRepository gerenteRepository;
    private final CriptografiaSenha criptografiaSenha;

    public CriarGerenteUseCase(GerenteRepository gerenteRepository, CriptografiaSenha criptografiaSenha) {
        this.gerenteRepository = gerenteRepository;
        this.criptografiaSenha = criptografiaSenha;
    }

    public void executar(CriarGerenteDTO criarGerenteDTO, String emailMaster) {

        if((emailMaster == null || emailMaster.isBlank())) {
            boolean existeGerenteCadastrado = gerenteRepository.existeGerenteCadastrado();
            if(existeGerenteCadastrado) {
                throw new RegraNegocioException("Ja existe um gerente. Solicite outro cadastrado ao Gerente Master");
            }
        } else {
            gerenteRepository.buscarPorEmailMaster(emailMaster)
                    .orElseThrow(() -> new RegraNegocioException("Email master não encontrado."));
        }

        Gerente gerente = new Gerente(GerenteId.gerarId(),
                                      criarGerenteDTO.nome(),
                                      criarGerenteDTO.email(),
                                      criptografiaSenha.criptografar(criarGerenteDTO.senha()),
                                      PerfilGerente.valueOf(criarGerenteDTO.perfil())
        );
        gerenteRepository.salvar(gerente);
    }
}
