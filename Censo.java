/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;
/**
 *
 * @author lumi
 */

// model/Censo.java


public class Censo {

    private static int proximoCodigo = 1; // Para gerar codigos unicos
    private int codigo; // Adicionar um código unico para cada censo
    private LocalDate data;
    private LocalTime hora;
    private double direcaoNavegacao;
    private double velocidadeNavegacao;
    private double velocidadeVento;
    private double direcaoVento;
    private double pressao;
    private double latitude;
    private double longitude;
    private double profundidade;
    private Leitura seguidoras;
    private Leitura continuo;
    private Leitura[] instantaneo = new Leitura[10];
    private String statusCenso; //atributo: "Concluido", "Cancelado"
    private Observador observador; // Novo atributo: o observador que registrou o censo

    // Construtor principal
    public Censo(double direcaoNavegacao, double velocidadeNavegacao, double velocidadeVento,
                 double direcaoVento, double pressao, double latitude, double longitude,
                 double profundidade, Leitura seguidoras, Leitura continuo, Observador observador) {
        this.codigo = proximoCodigo++;
        this.data = LocalDate.now();
        this.hora = LocalTime.now();
        this.direcaoNavegacao = direcaoNavegacao;
        this.velocidadeNavegacao = velocidadeNavegacao;
        this.velocidadeVento = velocidadeVento;
        this.direcaoVento = direcaoVento;
        this.pressao = pressao;
        this.latitude = latitude;
        this.longitude = longitude;
        this.profundidade = profundidade;
        this.seguidoras = seguidoras;
        this.continuo = continuo;
        this.statusCenso = "Concluido"; // Por padrão, o censo é criado como "Concluido"
        this.observador = observador; // Atribui o observador
    }

    // Construtor sem Observador (menos recomendado, mas mantido se necessário)
    public Censo(double direcaoNavegacao, double velocidadeNavegacao, double velocidadeVento,
                 double direcaoVento, double pressao, double latitude, double longitude,
                 double profundidade, Leitura seguidoras, Leitura continuo) {
        this(direcaoNavegacao, velocidadeNavegacao, velocidadeVento, direcaoVento,
             pressao, latitude, longitude, profundidade, seguidoras, continuo, null); // Observador nulo
    }

    // Getters e Setters
    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public LocalDate getData() {
        return data;
    }

    public LocalTime getHora() {
        return hora;
    }

    public double getDirecaoNavegacao() {
        return direcaoNavegacao;
    }

    public double getVelocidadeNavegacao() {
        return velocidadeNavegacao;
    }

    public double getVelocidadeVento() {
        return velocidadeVento;
    }

    public double getDirecaoVento() {
        return direcaoVento;
    }

    public double getPressao() {
        return pressao;
    }

    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public double getProfundidade() {
        return profundidade;
    }

    public Leitura getSeguidoras() {
        return seguidoras;
    }

    public Leitura getContinuo() {
        return continuo;
    }

    public Leitura[] getInstantaneo() {
        return instantaneo;
    }

    public String getStatusCenso() {
        return statusCenso;
    }

    public Observador getObservador() {
        return observador;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public void setHora(LocalTime hora) {
        this.hora = hora;
    }

    public void setDirecaoNavegacao(double direcaoNavegacao) {
        this.direcaoNavegacao = direcaoNavegacao;
    }

    public void setVelocidadeNavegacao(double velocidadeNavegacao) {
        this.velocidadeNavegacao = velocidadeNavegacao;
    }

    public void setVelocidadeVento(double velocidadeVento) {
        this.velocidadeVento = velocidadeVento;
    }

    public void setDirecaoVento(double direcaoVento) {
        this.direcaoVento = direcaoVento;
    }

    public void setPressao(double pressao) {
        this.pressao = pressao;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    public void setProfundidade(double profundidade) {
        this.profundidade = profundidade;
    }

    public void setSeguidoras(Leitura seguidoras) {
        this.seguidoras = seguidoras;
    }

    public void setContinuo(Leitura continuo) {
        this.continuo = continuo;
    }

    public void setInstantaneo(Leitura[] instantaneo) {
        this.instantaneo = instantaneo;
    }

    public void setStatusCenso(String statusCenso) {
        this.statusCenso = statusCenso;
    }

    public void setObservador(Observador observador) {
        this.observador = observador;
    }

    /**
     * Marca o censo como "Cancelado" e suas leituras incompletas.
     */
    public void cancelarCenso() {
        this.statusCenso = "Cancelado";
        if (this.seguidoras == null) {
            this.seguidoras = new Leitura("cancelada");
        } else {
            this.seguidoras.setStatus("cancelada");
        }
        if (this.continuo == null) {
            this.continuo = new Leitura("cancelada");
        } else {
            this.continuo.setStatus("cancelada");
        }
        for (int i = 0; i < instantaneo.length; i++) {
            if (instantaneo[i] == null) {
                instantaneo[i] = new Leitura("cancelada");
            } else {
                instantaneo[i].setStatus("cancelada");
            }
        }
    }

    /**
     * Copia os dados de outro objeto Censo para este.
     * @param novosDados O objeto Censo com os novos dados.
     */
    public void setCenso(Censo novosDados) {
        // Não copia o código, data ou hora, pois são únicos do censo.
        this.direcaoNavegacao = novosDados.getDirecaoNavegacao();
        this.velocidadeNavegacao = novosDados.getVelocidadeNavegacao();
        this.velocidadeVento = novosDados.getVelocidadeVento();
        this.direcaoVento = novosDados.getDirecaoVento();
        this.pressao = novosDados.getPressao();
        this.latitude = novosDados.getLatitude();
        this.longitude = novosDados.getLongitude();
        this.profundidade = novosDados.getProfundidade();
        this.seguidoras = novosDados.getSeguidoras(); // Atribui a referência (cuidado com mutabilidade)
        this.continuo = novosDados.getContinuo();     // Atribui a referência
        this.instantaneo = novosDados.getInstantaneo(); // Atribui a referência
        this.statusCenso = novosDados.getStatusCenso();
        this.observador = novosDados.getObservador(); // Atribui a referência
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Censo{");
        sb.append("codigo=").append(codigo);
        sb.append(", data=").append(data.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        sb.append(", hora=").append(hora.format(DateTimeFormatter.ofPattern("HH:mm:ss")));
        sb.append(", direcaoNavegacao=").append(direcaoNavegacao);
        sb.append(", velocidadeNavegacao=").append(velocidadeNavegacao);
        sb.append(", velocidadeVento=").append(velocidadeVento);
        sb.append(", direcaoVento=").append(direcaoVento);
        sb.append(", pressao=").append(pressao);
        sb.append(", latitude=").append(latitude);
        sb.append(", longitude=").append(longitude);
        sb.append(", profundidade=").append(profundidade);
        sb.append(", seguidoras=").append(seguidoras != null ? seguidoras.toString() : "<não coletada>");
        sb.append(", continuo=").append(continuo != null ? continuo.toString() : "<não coletada>");
        sb.append(", instantaneo=[");
        for (int i = 0; i < instantaneo.length; i++) {
            if (instantaneo[i] != null) {
                sb.append(instantaneo[i].toString());
            } else {
                sb.append("<não coletada>"); // Ou apenas null
            }
            if (i < instantaneo.length - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        sb.append(", statusCenso='").append(statusCenso).append('\'');
        sb.append(", observador=").append(observador != null ? observador.getNome() : "N/A"); // Mostra o nome do observador
        sb.append('}');
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Censo censo = (Censo) o;
        return codigo == censo.codigo; // Censos são iguais se tiverem o mesmo código
    }

    @Override
    public int hashCode() {
        return Objects.hash(codigo);
    }
}