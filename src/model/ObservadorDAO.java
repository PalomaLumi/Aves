// model/ObservadorDAO.java
package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

/**
 * DAO para gerenciar operações CRUD de objetos Observador.
 * @author lumi
 */
public class ObservadorDAO implements OperacoesDAO<Observador> {
    private final HashMap<String, Observador> observadoresRegistrados = new HashMap<>();
        
    // Singleton pattern para garantir uma única instância do ObservadorDAO
    private static ObservadorDAO instance;
    public static ObservadorDAO getInstance () {
        if (instance == null) {
            instance = new ObservadorDAO();
        }
        return instance;
    }

    private ObservadorDAO() {
        // Construtor privado para Singleton
    }

    public HashMap<String, Observador> getObservadoresRegistrados() {
        return observadoresRegistrados;
    }
     
    /**
    * O método de cadastro. 
     * @param login
     * @param senha
     * @param tipo
     * @param nome
     * @param instituicao
     * @param experiencia
    * @return true se o cadastro foi bem-sucedido, false se o login já existe.
    */
    public boolean cadastrarObservador(String login, String senha, TipoUsuario tipo, String nome, String instituicao, ExObservador experiencia) {
        if (observadoresRegistrados.containsKey(login.toLowerCase())) {
        return false; // Login já existe
        }
        // 1. Cria primeiro o objeto de conta com os dados de segurança
        Usuario novaConta = new Usuario(login, senha, tipo);

        // 2. Cria o objeto Observador, passando a conta recém-criada
        Observador novoObservador = new Observador(nome, instituicao, experiencia,novaConta);

        // 3. Adiciona o OBSERVADOR (que contém o usuário) à lista principal
        observadoresRegistrados.put(login.toLowerCase(), novoObservador);

        return true;
    }

    @Override
    public void inserir(Observador t) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public boolean excluir(Observador t) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public boolean pesquisar(Observador t) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Observador buscar(Object o) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}