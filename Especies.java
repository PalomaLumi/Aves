// model/Especies.java
package model;

import java.util.Objects;

/**
 * Representa uma espécie de ave marinha com seus dados científicos e geográficos.
 * * @author lumi
 */
public class Especies {
    private String nomeCientifico;
    private String nomePopular;
    private double limiteN;
    private double limiteS;

    /**
     * Construtor para criar uma nova instância de Especies.
     * @param nomeCientifico Nome científico da ave marinha.
     * @param nomePopular Nome popular da ave marinha.
     * @param limiteN Limite de latitude norte em que a espécie foi avistada de acordo com dados bibliográficos.
     * @param limiteS Limite de latitude sul em que a espécie foi avistada de acordo com dados bibliográficos.
     */
    public Especies(String nomeCientifico, String nomePopular, double limiteN, double limiteS) {
        this.nomeCientifico = nomeCientifico;
        this.nomePopular = nomePopular;
        this.limiteN = limiteN;
        this.limiteS = limiteS;
    }

    // Getters
    public String getNomeCientifico() {
        return nomeCientifico;
    }

    public String getNomePopular() {
        return nomePopular;
    }

    public double getLimiteN() {
        return limiteN;
    }

    public double getLimiteS() {
        return limiteS;
    }

    // Setters
    public void setNomeCientifico(String nomeCientifico) {
        this.nomeCientifico = nomeCientifico;
    }

    public void setNomePopular(String nomePopular) {
        this.nomePopular = nomePopular;
    }

    public void setLimiteN(double limiteN) {
        this.limiteN = limiteN;
    }

    public void setLimiteS(double limiteS) {
        this.limiteS = limiteS;
    }

    @Override
    public String toString() {
        return "Espécie: " + nomeCientifico + " (" + nomePopular + "), Limites Lat.: N " + limiteN + "°, S " + limiteS + "°";
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 13 * hash + Objects.hashCode(this.nomeCientifico);
        hash = 13 * hash + Objects.hashCode(this.nomePopular);
        hash = 13 * hash + (int) (Double.doubleToLongBits(this.limiteN) ^ (Double.doubleToLongBits(this.limiteN) >>> 32));
        hash = 13 * hash + (int) (Double.doubleToLongBits(this.limiteS) ^ (Double.doubleToLongBits(this.limiteS) >>> 32));
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        final Especies other = (Especies) obj;
        return Double.doubleToLongBits(this.limiteN) == Double.doubleToLongBits(other.limiteN) &&
               Double.doubleToLongBits(this.limiteS) == Double.doubleToLongBits(other.limiteS) &&
               Objects.equals(this.nomeCientifico, other.nomeCientifico) &&
               Objects.equals(this.nomePopular, other.nomePopular);
    }
}