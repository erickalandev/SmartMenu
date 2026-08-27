package br.com.fiap.smartmenu.gerenciamento.application.dto;

public record CriarGerenteDTO(
        String nome,
        String email,
        String senha,
        String perfil) {
}
