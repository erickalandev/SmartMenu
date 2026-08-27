package br.com.fiap.smartmenu.restaurante.application.usecase;

import br.com.fiap.smartmenu.restaurante.domain.mesa.Mesa;
import br.com.fiap.smartmenu.restaurante.domain.mesa.MesaRepository;

import java.util.List;

public class CadastrarMesaUseCase {

    private final MesaRepository mesaRepository;

    public CadastrarMesaUseCase(MesaRepository mesaRepository) {
        this.mesaRepository = mesaRepository;
    }

    public void executar(List<Integer> numeroMesa) {
        List<Mesa> mesa = numeroMesa.stream()
                .map(Mesa::new)
                .toList();
        mesaRepository.salvarTodos(mesa);
    }
}
