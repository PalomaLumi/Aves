// model/Usuario.java
package model;

import java.util.Objects;
import model.TipoUsuario; 
/**
 * Representa um usuário do sistema, com login (email), senha e tipo de usuário.
 * * @author lumi
 */
public class Usuario {
    private String login; // no nosso caso é o email
    private String senha;
    private final TipoUsuario tipo; //Administrador ou Observador ( para permissoes ainda nao implementei...)
    private Observador perfilObservador;

    public Usuario(String login, String senha, TipoUsuario tipo, Observador perfilObservador) {
        this.login = login;
        this.senha = senha;
        this.tipo = tipo;
        this.perfilObservador = perfilObservador;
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
        return Objects.equals(login, usuario.login); // Usuários são iguais se tiverem o mesmo login (email)
    }

    @Override
    public int hashCode() {
        return Objects.hash(login);
    }

    public String getUsername() {
       return this.login;
    }
}