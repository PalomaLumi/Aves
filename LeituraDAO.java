// model/LeituraDAO.java
package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;

/**
 * DAO para gerenciar operações CRUD de objetos Leitura.
 * Esta classe é um exemplo de como gerenciar Leituras globalmente,
 * se elas precisassem existir independentemente de um Censo específico.
 * Lembre-se que Leituras já estão diretamente contidas na classe Censo.
 *
 * Para operações de Leitura DENTRO de um Censo, utilize o CensoDAO
 * para manipular o objeto Censo e suas propriedades de Leitura.
 * * @author lumi
 */
public class LeituraDAO implements OperacoesDAO<Leitura> {

    private final ArrayList<Leitura> leiturasRegistradas;
    private static int proximoId = 1; // Para dar um ID único a cada leitura registrada

    // Singleton pattern para garantir uma única instância do LeituraDAO
    private static LeituraDAO instance;
    public static LeituraDAO getInstance () {
        if (instance == null) {
            instance = new LeituraDAO();
        }
        return instance;
    }

    // O construtor privado para Singleton
    private LeituraDAO() {
        this.leiturasRegistradas = new ArrayList<>();
    }

    @Override
    public void inserir(Leitura leitura) {
        leiturasRegistradas.add(leitura);
        leitura.setId(proximoId++); // Atribui um ID ao inserir
    }

    @Override
    public boolean pesquisar(Leitura leitura) {
        return leiturasRegistradas.contains(leitura);
    }

    @Override
    public boolean excluir(Leitura leitura) {
        return leiturasRegistradas.remove(leitura);
    }

    @Override
    public Leitura buscar(Object o) {
        if (o instanceof Integer) {
            int id = (Integer) o;
            for (Leitura leitura : leiturasRegistradas) {
                if (leitura.getId() == id) {
                    return leitura;
                }
            }
        } else if (o instanceof String) { // Buscar por espécie, por exemplo
            String especie = (String) o;
            for (Leitura leitura : leiturasRegistradas) {
                if (leitura.getEspecie().equalsIgnoreCase(especie)) {
                    return leitura;
                }
            }
        }
        return null;
    }

    /**
     * Retorna uma lista imutável de todas as leituras registradas.
     * @return Uma lista de Leitura.
     */
    public ArrayList<Leitura> listar() {
        return new ArrayList<>(leiturasRegistradas); // Retorna uma cópia
    }

    /**
     * Edita uma leitura existente com novos dados, buscando pelo ID.
     * @param id O ID da leitura a ser editada.
     * @param novosDados O objeto Leitura com os novos dados.
     * @return true se a edição foi bem-sucedida, false caso contrário.
     */
    public boolean editar(int id, Leitura novosDados) {
        Leitura leituraExistente = buscar(id); // Usa o método buscar por ID
        if (leituraExistente != null) {
            leituraExistente.setEspecie(novosDados.getEspecie());
            leituraExistente.setContagem(novosDados.getContagem());
            leituraExistente.setStatus(novosDados.getStatus()); // Atualiza o status também
            return true;
        }
        return false;
    }

    /**
     * Retorna uma cópia imutável da lista de leituras registradas.
     * @return Uma lista imutável de Leituras.
     */
    public ArrayList<Leitura> getLeiturasRegistradas() {
        return new ArrayList<>(leiturasRegistradas);
    }
}