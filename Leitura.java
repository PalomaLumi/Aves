
// model/Leitura.java
/**
 *
 * @author lumi
 * 
 */
package model;

import java.util.Objects;

public class Leitura {
    private int id; // ID para uso em DAOs globais, se necessário
    private String especie;
    private int contagem;
    private String status; // Novo atributo: "realizada" ou "cancelada"

    // Construtor principal para leituras normais
    public Leitura(String especie, int contagem) {
        this.especie = especie;
        this.contagem = contagem;
        this.status = "realizada"; // Por padrão, uma leitura é realizada
    }

    // Construtor para casos onde o ID já é conhecido (util se um LeituraDAO fosse necessário)
    public Leitura(int id, String especie, int contagem) {
        this.id = id;
        this.especie = especie;
        this.contagem = contagem;
        this.status = "realizada";
    }

    // Construtor para uma leitura "cancelada" (usado internamente em Censo)
    public Leitura(String status) { // Para criar uma Leitura que representa um cancelamento
        this.especie = "<cancelada>";
        this.contagem = 0; // Contagem 0 para leitura cancelada
        this.status = status; // Deve ser "cancelada"
    }

    // Getters e Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getEspecie() { return especie; }
    public void setEspecie(String especie) { this.especie = especie; }
    public int getContagem() { return contagem; }
    public void setContagem(int contagem) { this.contagem = contagem; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        if ("cancelada".equalsIgnoreCase(status)) {
            return "<cancelada>";
        }
        return "Leitura{" +
               (id != 0 ? "id=" + id + ", " : "") + // Inclui ID apenas se não for 0
               "especie='" + especie + '\'' +
               ", contagem=" + contagem +
               ", status='" + status + '\'' +
               '}';
    }

    // Equals e HashCode para comparação. Ajustados para lidar com status "cancelada"
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Leitura leitura = (Leitura) o;
        // Se o ID for definido (não 0), compara por ID
        if (this.id != 0 && leitura.id != 0) {
            return id == leitura.id;
        }
        // Se ambos são leituras canceladas, compara apenas o status e a espécie literal
        if ("cancelada".equalsIgnoreCase(this.status) && "cancelada".equalsIgnoreCase(leitura.status)) {
            return Objects.equals(this.especie, leitura.especie); // Ambos são "<cancelada>"
        }
        // Caso contrário, compara pelos campos normais
        return Objects.equals(especie, leitura.especie) &&
               contagem == leitura.contagem &&
               Objects.equals(status, leitura.status);
    }

    @Override
    public int hashCode() {
        if (this.id != 0) {
            return Objects.hash(id);
        }
        return Objects.hash(especie, contagem, status);
    }
}