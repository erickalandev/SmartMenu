package br.com.fiap.smartmenu.infrastructure.response;

import br.com.fiap.smartmenu.restaurante.domain.mesa.Mesa;

import java.util.Set;

public record RestauranteMesasDTO(Set<Mesa> mesas) {
}
