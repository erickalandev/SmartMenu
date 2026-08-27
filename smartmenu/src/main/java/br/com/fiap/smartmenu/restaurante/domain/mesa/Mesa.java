package br.com.fiap.smartmenu.restaurante.domain.mesa;

import br.com.fiap.smartmenu.atendimento.domain.ComandaId;
import br.com.fiap.smartmenu.shared.domain.exception.RegraNegocioException;

public class Mesa {

    private final Integer numero;
    private StatusMesa status;
    private ComandaId comandaAtiva;

    public Mesa(Integer numero) {
        this.numero = numero;
        this.status = StatusMesa.DISPONIVEL;
    }

    public Mesa(Integer numero, StatusMesa status, ComandaId id) {
        this.numero = numero;
        this.status = status;
        this.comandaAtiva = id;
    }

    public void ocupar(ComandaId comandaId) {
        if(status != StatusMesa.DISPONIVEL) {
            throw new RegraNegocioException("A mesa já está ocupada");
        }
        this.comandaAtiva = comandaId;
        this.status = StatusMesa.OCUPADA;
    }

    public void liberar() {
        if(status != StatusMesa.OCUPADA) {
            throw new RegraNegocioException("A mesa ja esta disponivel");
        }
        this.comandaAtiva = null;
        this.status = StatusMesa.DISPONIVEL;
    }

    public Integer getNumero() {
        return numero;
    }

    public StatusMesa getStatus() {
        return status;
    }

    public ComandaId getComandaAtiva() {
        return comandaAtiva;
    }
}
