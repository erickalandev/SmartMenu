package br.com.fiap.smartmenu.gerenciamento.domain;

public class Gerente {
    private final GerenteId id;
    private String nome;
    private String email;
    private String senha;
    private PerfilGerente perfil;

    public Gerente(GerenteId id, String nome, String email, String senha, PerfilGerente perfil) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.perfil = perfil;
    }

    public boolean ehMaster() {
        return perfil == PerfilGerente.MASTER;
    }

    public GerenteId getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public String getSenha() {
        return senha;
    }

    public PerfilGerente getPerfil() {
        return perfil;
    }
}
