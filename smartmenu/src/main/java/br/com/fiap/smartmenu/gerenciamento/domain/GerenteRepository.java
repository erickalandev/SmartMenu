package br.com.fiap.smartmenu.gerenciamento.domain;

import java.util.Optional;

public interface GerenteRepository {

    Gerente salvar(Gerente gerente);
    Boolean existeGerenteCadastrado();
    Optional<Gerente> buscarPorEmail(String email);
    Optional<Gerente> buscarPorEmailMaster(String email);

}
