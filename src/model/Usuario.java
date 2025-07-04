package model;

import java.util.Objects;
import model.TipoUsuario; 
/**
 * Representa um usuário do sistema, com login (email), senha e tipo de usuário.
 * * @author lumi
 */
public class Usuario {
    private String login; // é o email
    private String senha;
    private final TipoUsuario tipo; //Administrador ou apenas Observador 
    
    // DEIXEI USUARIO SEPARADO, MAS CONTIDO EM Observador 
     public Usuario(String login, String senha, TipoUsuario tipo) {// este contrutor para caso seja apenas adm, ou apenas usuario comum , e nao seja pesquisaro, observador..
        this.login = login;
        this.senha = senha;
        this.tipo =tipo ;
    }
    // Getters
    public String getLogin() {
        return login;
    }

    public String getSenha() {
        return senha;
    }
    
    public TipoUsuario getTipo() {
        return this.tipo;
    }

    
    // Setters
    public void setLogin(String login) {
        this.login = login;
    }

    public void setSenha(String senha) {
        this.senha = senha;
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
     return Objects.equals(login, usuario.login) && Objects.equals(senha, usuario.senha);
}

    @Override
    public int hashCode() {
        return Objects.hash(login,senha);
    }

    public String getUsername() {
       return this.login;
    }
}