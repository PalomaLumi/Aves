// model/Observador.java
package model;

/**
 * Representa um observador que realiza os censos.
 * Contém informações como nome, experiência, instituição e o usuário associado.
 * * @author 2024020183
 */
public class Observador {
    private String nome;
    private int experiencia; // número de vezes que já embarcou
    private String instituicao;
    private Usuario usuario;

    /**
     * Construtor para criar um novo observador.
     * @param nome O nome do observador.
     * @param usuario O objeto Usuario associado a este observador.
     * @param instituicao
     * @param experiencia
     */
    public Observador(String nome, Usuario usuario, String instituicao, int experiencia) {
        this.nome = nome;
        this.usuario = usuario;
        this.experiencia= experiencia; // número de vezes que já embarcou       
        this.instituicao=instituicao;
    }
    
     public Observador(String nome, Usuario usuario) {
        this.nome = nome;
        this.usuario = usuario;
        this.instituicao = "Nao informada"; // Valor padrão
        this.experiencia = 0;
    }
    // Getters e Setters
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getExperiencia() {
        return experiencia;
    }

    public void setExperiencia(int experiencia) {
        this.experiencia = experiencia;
    }

    public String getInstituicao() {
        return instituicao;
    }

    public void setInstituicao(String instituicao) {
        this.instituicao = instituicao;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    /**
     * Atualiza os dados do observador com base em um novo objeto Observador.
     * @param novosDados O objeto Observador contendo os novos dados.
     */
    public void setObservador(Observador novosDados) {
        this.nome = novosDados.getNome();
        this.experiencia = novosDados.getExperiencia();
        this.instituicao = novosDados.getInstituicao();
        this.usuario = novosDados.getUsuario(); // Pode precisar de lógica mais profunda se Usuario for complexo
    }

    @Override
    public String toString() {
        return "Observador{" + "nome='" + nome + '\'' + ", experiencia=" + experiencia + ", instituicao='" + instituicao + '\'' + '}';
    }

    int getCodigo() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}