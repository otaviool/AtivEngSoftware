public package br.exemplo.atividade;

public class CadastroServiceTest {
    private final AuthService auth;

    public CadastroService(AuthService auth) {
        this.auth = auth;
    }

    public boolean cadastrar(String email, String senha) {
        if (!auth.isEmailValido(email)) {
            System.out.println("E-mail inválido.");
            return false;
        }

        try {
            String hash = auth.hashSenha(senha);
            System.out.println("Usuário cadastrado! HASH gerado: " + hash);
            return true;
        } catch (IllegalArgumentException e) {
            System.out.println("Senha inválida: " + e.getMessage());
            return false;
        }
    }
}
 {
    
}
