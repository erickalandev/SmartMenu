package br.com.fiap.smartmenu.restaurante.domain.mesa;

import java.util.List;
import java.util.Optional;
import java.util.Set;

public interface MesaRepository {

    void salvarTodos(List<Mesa> mesas);
    Optional<Mesa> buscarPorNumero(Integer numero);
    void atualizarOcupacao(Mesa mesa);
    Set<Mesa> buscarTodasMesasPorStatus(StatusMesa status);

    Optional<Mesa> buscarMesaPorNumeroMesaEStatus(Integer numeroMesa, StatusMesa status);
}
