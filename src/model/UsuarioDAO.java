// model/UsuarioDAO.java 
package model;

import java.util.ArrayList;
import java.util.Collections;// tinha pensado em usar collections , mas preferi ArrayList

/**
 * DAO para gerenciar operacoes CRUD de objetos Usuario.
 * * @author lumi
 */

// A classe declara que vai seguir o contrato da interface
public class UsuarioDAO implements OperacoesDAO<Usuario> {

    private final ArrayList<Usuario> usuarios = new ArrayList<>();
    
    private static UsuarioDAO instance;
    public static UsuarioDAO getInstance (){
        if (instance == null){ // verificar se é null
            instance = new UsuarioDAO();
        }
        return instance;
    }
    public UsuarioDAO() {// para testar as permissoes 
    Observador adminProfile = new Observador("Admin do Sistema","Sistema", ExObservador.AveEmb);
    usuarios.add(new Usuario("admin", "admin123", TipoUsuario.ADMIN, adminProfile));
    }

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
        if (o instanceof String login) {
            for (Usuario u : usuarios) {
                // Supondo que a classe Usuario tenha um getLogin()
                if (u.getLogin().equalsIgnoreCase(login)) {
                    return u;
                }
            }
        }
        return null;
    }

    /**
     * Metodo de autenticar o login 
     * @param login email do cadastro
     * @param senha senha do cadastro
     * @return os dados do usuario 
     */
    public Usuario autenticar(String login, String senha) {
        Usuario usuarioEncontrado = buscar(login);
        if (usuarioEncontrado != null && usuarioEncontrado.getSenha().equals(senha)) {
            return usuarioEncontrado;
        }
        return null;
    }
    
    /**
     * Metodo que cadastra o usuario
     * @param login e mail do cadastro
     * @param senha senha do cadastro
     * @param tipo se é administrador ou apenas observador
     * @param nome nome
     * @param instituicao instituicao de vinculo
     * @param experiencia qual grau de experiencia 
     * @return dados do usuario cadastrado
     */
    public boolean cadastrar(String login, String senha, TipoUsuario tipo, String nome, String instituicao, ExObservador experiencia) {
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