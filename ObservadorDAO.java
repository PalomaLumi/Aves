// model/ObservadorDAO.java
package model;

import java.util.ArrayList;
import java.util.Collections;

/**
 * DAO para gerenciar operações CRUD de objetos Observador.
 * * @author 2024020183
 */
public class ObservadorDAO implements OperacoesDAO<Observador> {
     private final ArrayList<Observador> observadores = new ArrayList<>();
     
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
     
    @Override
    public void inserir(Observador o) {
         observadores.add(o);
    }
    
    @Override
    public boolean pesquisar(Observador o) {
        return observadores.contains(o);
    }
  
    @Override
    public Observador buscar(Object o) {
        if (o instanceof String) { // Buscar por nome do observador
            String nome = (String) o;
            for (Observador obs : observadores) {
                if (obs.getNome().equalsIgnoreCase(nome)) {
                    return obs;
                }
            }
        } else if (o instanceof Usuario) { // Buscar por usuário associado
            Usuario user = (Usuario) o;
            for (Observador obs : observadores) {
                if (obs.getUsuario() != null && obs.getUsuario().equals(user)) {
                    return obs;
                }
            }
        }
        return null; // Retorna null se não encontrar ou tipo de busca inválido
    }
    
    /**
     * Lista todos os observadores cadastrados.
     * @return Uma lista imutável de Observador.
     */
    public ArrayList<Observador> listar() {
        return new ArrayList<>(observadores); // Retorna uma cópia
    }

    /**
     * Edita os dados de um observador existente, buscando pelo seu nome.
     * @param nomeObservador O nome do observador a ser editado.
     * @param novosDados O objeto Observador com os novos dados.
     * @return true se a edição foi bem-sucedida, false caso contrário.
     */
    public boolean editar(String nomeObservador, Observador novosDados) {
        Observador obsExistente = buscar(nomeObservador);
        if (obsExistente != null) {
            obsExistente.setObservador(novosDados);
            return true;
        }
        return false;
    }

    @Override
    public boolean excluir(Observador o) {
        return observadores.remove(o);
    }
}