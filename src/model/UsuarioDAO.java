// model/UsuarioDAO.java (NOVO ARQUIVO SE NÃO EXISTIR, OU ATUALIZADO)
package model;

import java.util.ArrayList;
import java.util.Collections;

/**
 * DAO para gerenciar operacoes CRUD de objetos Usuario.
 * * @author lumi
 */


// A classe declara que vai seguir o contrato da interface
public class UsuarioDAO implements OperacoesDAO<Usuario> {

    private final ArrayList<Usuario> usuarios = new ArrayList<>();
    
    public UsuarioDAO() {
        usuarios.add(new Usuario("admin@example.com", "admin123", "admin"));
        usuarios.add(new Usuario("user@example.com", "user123", "Observador"));
    }

    // --- MÉTODOS DA INTERFACE OPERACOESDAO ---
    @Override
    public void inserir(Usuario u) {
        usuarios.add(u);
    }
    
    @Override
    public boolean excluir(Usuario u) {
        return usuarios.remove(u);
    }
    
    @Override
    public boolean pesquisar(Usuario u) {
        // A pesquisa genérica pode simplesmente verificar se o objeto existe na lista
        return usuarios.contains(u);
    }

    @Override
    public Usuario buscar(Object o) {
        if (o instanceof String) {
            String login = (String) o;
            for (Usuario u : usuarios) {
                // Supondo que a classe Usuario tenha um getLogin()
                if (u.getLogin().equalsIgnoreCase(login)) {
                    return u;
                }
            }
        }
        return null;
    }

    // --- MÉTODOS ESPECÍFICOS DO USUARIODAO ---
    
    /**
     * Este método NÃO VEM da interface. É uma funcionalidade extra desta classe.
     */
    public Usuario autenticar(String login, String senha) {
        Usuario usuarioEncontrado = buscar(login);
        if (usuarioEncontrado != null && usuarioEncontrado.getSenha().equals(senha)) {
            return usuarioEncontrado;
        }
        return null;
    }
    
    /**
     * Este método também é específico e não vem da interface.
     */
    public boolean cadastrar(String login, String senha) {
        if (buscar(login) != null) {
            return false; 
        }
        Usuario novoUsuario = new Usuario(login, senha, "Observador"); // Supondo um construtor
        this.inserir(novoUsuario); // Reutiliza o método da própria classe
        return true;
    }
    
    //Listar Usuario
    public ArrayList<Usuario> listar() {
        return new ArrayList<>(usuarios);
    }
}