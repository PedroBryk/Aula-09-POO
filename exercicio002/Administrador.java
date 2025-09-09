package exercicio002;

public class Administrador implements Autenticavel {
    private String login;
    private String senha;

    public Administrador(String login, String senha) {
        this.login = login;
        this.senha = senha;
    }

    @Override
    public boolean autenticar(String senha) {
        return this.senha.equals(senha);
    }

    public String getLogin() {
        return login;
    }
}

