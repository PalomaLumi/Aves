// model/UsuarioDAO.java (NOVO ARQUIVO SE NÃO EXISTIR, OU ATUALIZADO)
package model;

import java.util.ArrayList;
import java.util.Collections;

/**
 * DAO para gerenciar operações CRUD de objetos Usuario.
 * * @author lumi
 */
public class UsuarioDAO implements OperacoesDAO<Usuario> {

    private final ArrayList<Usuario> usuarios = new ArrayList<>();

    // Singleton pattern
    private static UsuarioDAO instance;

    public static UsuarioDAO getInstance() {
        if (instance == null) {
            instance = new UsuarioDAO();
        }
        return instance;
    }

    private UsuarioDAO() {
        // Construtor privado para Singleton
        // Adicionar alguns usuários de teste (opcional)
        usuarios.add(new Usuario("admin@example.com", "admin123", "admin"));
        usuarios.add(new Usuario("user@example.com", "user123", "comum"));
    }

    @Override
    public void inserir(Usuario u) {
        usuarios.add(u);
    }

    @Override
    public boolean pesquisar(Usuario u) {
        return usuarios.contains(u);
    }

    @Override
    public boolean excluir(Usuario u) {
        return usuarios.remove(u);
    }

    @Override
    public Usuario buscar(Object o) {
        if (o instanceof String) {
            String login = (String) o;
            for (Usuario u : usuarios) {
                if (u.getLogin().equalsIgnoreCase(login)) {
                    return u;
                }
            }
        }
        return null;
    }

    /**
     * Lista todos os usuários cadastrados.
     * @return Uma lista imutável de Usuario.
     */
    public ArrayList<Usuario> listar() {
        return new ArrayList<>(usuarios); // Retorna uma cópia
    }

    /**
     * Autentica um usuário com base no login e senha.
     * @param login O login (email) do usuário.
     * @param senha A senha do usuário.
     * @return O objeto Usuario se a autenticação for bem-sucedida, null caso contrário.
     */
    public Usuario autenticar(String login, String senha) {
        Usuario usuarioEncontrado = buscar(login);
        if (usuarioEncontrado != null && usuarioEncontrado.getSenha().equals(senha)) {
            return usuarioEncontrado;
        }
        return null;
    }
}