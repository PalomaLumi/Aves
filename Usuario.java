// model/Usuario.java
package model;

import java.util.Objects;

/**
 * Representa um usuário do sistema, com login (email), senha e tipo de usuário.
 * * @author lumi
 */
public class Usuario {
    private String login; // no nosso caso é o email
    private String senha;
    private String tipo; // Ex: "comum", "admin"

    /**
     * Construtor padrão. Define o tipo como "comum".
     */
    public Usuario() {
        this.tipo = "comum";
    }

    /**
     * Construtor para criar um usuário com login e senha. Define o tipo como "comum".
     * @param login O email do usuário, usado como login.
     * @param senha A senha do usuário.
     */
    public Usuario(String login, String senha) {
        this(); // Chama o construtor padrão para inicializar o tipo
        this.login = login;
        this.senha = senha;
    }
    
    /**
     * Construtor para criar um usuário com login, senha e tipo.
     * @param login O email do usuário, usado como login.
     * @param senha A senha do usuário.
     * @param tipo O tipo de usuário (ex: "comum", "admin").
     */
    public Usuario(String login, String senha, String tipo) {
        this.login = login;
        this.senha = senha;
        this.tipo = tipo;
    }

    // Getters
    public String getLogin() {
        return login;
    }

    public String getSenha() {
        return senha;
    }
    
    public String getTipo() {
        return tipo;
    }

    // Setters
    public void setLogin(String login) {
        this.login = login;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    @Override
    public String toString() {
        return "Usuario{" + "login='" + login + '\'' + ", tipo='" + tipo + '\'' + '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Usuario usuario = (Usuario) o;
        return Objects.equals(login, usuario.login); // Usuários são iguais se tiverem o mesmo login (email)
    }

    @Override
    public int hashCode() {
        return Objects.hash(login);
    }
}