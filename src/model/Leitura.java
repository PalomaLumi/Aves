
// model/Leitura.java
/**
 * Esta classe esta dentro de censo, e somente  pode ser manipulada dentro do censo .
 * @author lumi
 */
package model;

import java.util.Objects;

public class Leitura {
    private String especie;
    private int contagem;
    
    // Construtor principal
    public Leitura(String especie, int contagem) {
        this.especie = especie;
        this.contagem = contagem;
    }
    // Getters e Setters
    public String getEspecie() { return especie; }
    public void setEspecie(String especie) { this.especie = especie; }
    public int getContagem() { return contagem; }
    public void setContagem(int contagem) { this.contagem = contagem; }
    
    @Override
    public String toString() {
         return "Leitura{" +
         "especie='" + especie + '\'' +
         ", contagem=" + contagem +
             '}';
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Leitura other = (Leitura) obj;
        return Objects.equals(this.especie, other.especie);
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 89 * hash + Objects.hashCode(this.especie);
        return hash;
    }       

    boolean isEmpty() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}