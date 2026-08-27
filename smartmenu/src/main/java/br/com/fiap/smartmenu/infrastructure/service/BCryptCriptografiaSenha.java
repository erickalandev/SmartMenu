package br.com.fiap.smartmenu.infrastructure.service;

import br.com.fiap.smartmenu.gerenciamento.domain.CriptografiaSenha;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class BCryptCriptografiaSenha implements CriptografiaSenha {

    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    @Override
    public String criptografar(String senha) {
        return encoder.encode(senha);
    }

    @Override
    public boolean validar(String senhaDigitada, String senhaArmazenada) {
        return encoder.matches(senhaDigitada, senhaArmazenada);
    }
}
