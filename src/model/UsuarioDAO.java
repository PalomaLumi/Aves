// model/UsuarioDAO.java (NOVO ARQUIVO SE NÃO EXISTIR, OU ATUALIZADO)
package model;

import java.util.ArrayList;
import java.util.Collections;
import model.TipoUsuario; 

/**
 * DAO para gerenciar operacoes CRUD de objetos Usuario.
 * * @author lumi
 */


// A classe declara que vai seguir o contrato da interface
public class UsuarioDAO implements OperacoesDAO<Usuario> {

    private final ArrayList<Usuario> usuarios = new ArrayList<>();
    
    public UsuarioDAO() {
    Observador adminProfile = new Observador("Admin do Sistema","Sistema", "N/A");
    usuarios.add(new Usuario("admin", "admin123", TipoUsuario.ADMIN, adminProfile));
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
 public boolean cadastrar(String login, String senha, TipoUsuario tipo, String nome, String instituicao, String experiencia) {
    if (buscar(login) != null) {
        return false; // Usuário já existe.
    }
    
    // 1. Cria primeiro o objeto de perfil do observador
    Observador novoPerfil = new Observador(nome, instituicao, experiencia);
    
    // 2. Cria o objeto de usuário, passando o perfil recém-criado
    Usuario novoUsuario = new Usuario(login, senha, tipo, novoPerfil);
    
    // 3. Insere o usuário (que contém o perfil) na lista
    this.inserir(novoUsuario);
    
    return true;
}
    
    //Listar Usuario
    public ArrayList<Usuario> listar() {
        return new ArrayList<>(usuarios);
    }
}