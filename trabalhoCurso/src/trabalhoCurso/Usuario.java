package trabalhoCurso;

public class Usuario {

    private String login;
    private String senha;

    public Usuario(String login,
                   String senha) {

        this.login = login;
        this.senha = senha;
    }

    public boolean fazerLogin(String login,
                              String senha) {

        return this.login.equals(login)
                && this.senha.equals(senha);
    }
}