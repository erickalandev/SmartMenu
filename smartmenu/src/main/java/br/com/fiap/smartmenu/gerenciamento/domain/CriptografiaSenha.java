package br.com.fiap.smartmenu.gerenciamento.domain;

public interface CriptografiaSenha {

    String criptografar(String senha);

    boolean validar(String senhaDigitada,
                    String senhaArmazenada);
}
