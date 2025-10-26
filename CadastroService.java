package br.exemplo.atividade;


public class CadastroService {
    public boolean cadastrar(String email, String senha) {
       
        if (email == null || !email.contains("@") || !email.contains(".")) {
            System.out.println("E-mail inválido");
            return false;
        }
        String hash = "HASH-" + senha + "-FIXO";

        System.out.println("Usuário salvo com " + hash);
        return true;
    }
}
