/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.ArrayList;
import java.time.format.DateTimeFormatter; // Manter se for usado em outro lugar, mas Censo já formata
import java.util.Calendar; // Pode ser removido, LocalDate e LocalTime são usados em Censo

/**
 *
 * @author lumi
 */


// model/CensoDAO.java


public class CensoDAO implements OperacoesDAO<Censo> {
    private final ArrayList<Censo> censos = new ArrayList<>();

    private static CensoDAO instance;
    public static CensoDAO getInstance (){
        if (instance == null){ // Corrigido para verificar se é null
            instance = new CensoDAO();
        }
        return instance;
    }

    // Construtor privado para Singleton
    private CensoDAO() {
        // Pode pré-carregar alguns censos de exemplo aqui se quiser
    }

///----
    @Override
    public void inserir(Censo c) {
        censos.add(c);
        System.out.println("Censo " + c.getCodigo() + " inserido com sucesso.");
    }

    @Override
    public boolean pesquisar(Censo c) {
        return censos.contains(c);
    }
    
    public ArrayList<Censo> listar() {
        return this.censos; // Retorna a lista completa
    }

//    public void listar() {
//        if (censos.isEmpty()) {
//            System.out.println("Nenhum censo registrado.");
//            return;
//        }
//        System.out.println("--- Lista de Censos Registrados ---");
//        for (Censo c : censos) {
//            System.out.println(c);
//        }
//        System.out.println("-----------------------------------");
//    }


     //Retorna null se a pessoa dona do cod nao esta no cadastro
    public Censo PesquisarByCod(int cod){
        for (Censo c : censos) { // Loop for-each é mais idiomático
            if (c.getCodigo() == cod) return c;
        }
        return null;
    }


    public boolean editar(int cod, Censo novosDados){
        Censo c = PesquisarByCod(cod);
        if (c != null){
            c.setCenso(novosDados); // Chama o método na própria classe Censo para copiar os dados
            System.out.println("Censo " + cod + " editado com sucesso.");
            return true;
        }
        System.out.println("Erro: Censo com código " + cod + " não encontrado para edição.");
        return false;
    }

    @Override
    public boolean excluir(Censo c) {
        if (censos.remove(c)) {
            System.out.println("Censo " + c.getCodigo() + " excluído com sucesso.");
            return true;
        }
        System.out.println("Erro: Censo " + (c != null ? c.getCodigo() : "nulo") + " não encontrado para exclusão.");
        return false;
    }

    @Override
    public Censo buscar(Object o) {
        if (o instanceof Integer) {
            int cod = (Integer) o;
            return PesquisarByCod(cod);
        }
        if (o instanceof Censo) {
            Censo censoBusca = (Censo) o;
            for (Censo c : censos) {
                if (c.equals(censoBusca)) {
                    return c;
                }
            }
        }
        return null;
    }

    /**
     * Marca um censo específico como "Cancelado" e suas leituras incompletas.
     * @param cod O código do censo a ser cancelado.
     * @return true se o censo foi cancelado com sucesso, false caso contrário.
     */
    public boolean cancelarCenso(int cod) {
        Censo censo = PesquisarByCod(cod);
        if (censo != null) {
            censo.cancelarCenso(); // Chama o método na própria classe Censo
            System.out.println("Censo " + cod + " cancelado com sucesso.");
            return true;
        }
        System.out.println("Erro: Censo com código " + cod + " não encontrado para cancelamento.");
        return false;
    }
}