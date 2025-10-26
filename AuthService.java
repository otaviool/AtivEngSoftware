public package br.exemplo.atividade;

import org.apache.commons.validator.routines.EmailValidator;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class AuthService {
    private final EmailValidator validador = EmailValidator.getInstance();
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public boolean isEmailValido(String email) {
        if (email == null || email.isEmpty()) return false;
        return validador.isValid(email);
    }

    public String hashSenha(String senha) {
        if (senha == null || senha.isEmpty())
            throw new IllegalArgumentException("Senha não pode ser nula ou vazia");
        return encoder.encode(senha);
    }

    public boolean confereSenha(String senhaPlano, String hash) {
        if (senhaPlano == null || hash == null || senhaPlano.isEmpty() || hash.isEmpty())
            return false;
        return encoder.matches(senhaPlano, hash);
    }
}
 {
    
}
