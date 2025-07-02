// model/Usuario.java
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
    private Observador perfilObservador;// todo usuario cadastrado é um observador, e DEVE informar todas as inf de Observador , independente de ser adm, no fim ficou que todo Usuario é observado , a diferença é que aqui define já retricoes de cada

    public Usuario(String login, String senha, TipoUsuario tipo, Observador perfilObservador) {
        this.login = login;
        this.senha = senha;
        this.tipo = tipo;
        this.perfilObservador = perfilObservador;
    }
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

     public Observador getPerfilObservador() {
        return perfilObservador;
    }

    // Setters
    public void setLogin(String login) {
        this.login = login;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public void setPerfilObservador(Observador perfilObservador) {
        this.perfilObservador = perfilObservador;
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