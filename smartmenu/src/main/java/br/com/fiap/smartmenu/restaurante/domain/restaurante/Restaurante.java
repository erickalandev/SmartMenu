package br.com.fiap.smartmenu.restaurante.domain.restaurante;

import br.com.fiap.smartmenu.atendimento.domain.Comanda;
import br.com.fiap.smartmenu.pedidos.domain.ItemPedido;
import br.com.fiap.smartmenu.pedidos.domain.Pedido;
import br.com.fiap.smartmenu.pedidos.domain.PedidoId;
import br.com.fiap.smartmenu.restaurante.domain.cardapio.Cardapio;
import br.com.fiap.smartmenu.restaurante.domain.mesa.Mesa;

import java.util.*;

public class Restaurante {
    private final Set<Mesa> mesas;
    private final Map<PedidoId, List<ItemPedido>> pedidos;

    public Restaurante(Set<Mesa> mesas) {
        this.mesas = mesas;
        this.pedidos = new HashMap<>();
    }

    public Restaurante(Map<PedidoId, List<ItemPedido>> pedidos) {
        this.mesas = new HashSet<>();
        this.pedidos = pedidos;
    }


    public Set<Mesa> getMesas() {
        return Set.copyOf(mesas);
    }

    public Map<PedidoId, List<ItemPedido>> getPedidos() {
        return Map.copyOf(pedidos);
    }
}
