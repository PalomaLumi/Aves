/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;
import java.util.ArrayList;

/**
 * VAMOS TENTAR
 *Esta classe encapsula aos dados coletados  nos censos realizados a cada uma hora durante a navegação
 * Sao tomados dados oceanograficose parametros de navegação, e após são realizados os censos para identificação e contagem das aves.
 * NAO IMPLEMENTEI , MAS DEPOIS PENSEI MELHOR E DADOS DE NAVEGAÇÃO DEVEM SER UMA CLASSE SEPARADA 
 * @author lumi
 */

public class Censo {
    /**
    * Contador estático para garantir que cada novo censo receba um código único.
    */
    private static int proximoCodigo = 1; // Para gerar codigos unicos
    private final int codigo; // Adicionar um código unico para cada censo
    private final LocalDate data;
    private final LocalTime hora;
    private double direcaoNavegacao;
    private double velocidadeNavegacao;
    private double velocidadeVento;
    private double direcaoVento;
    private double pressao;
    private double latitude;
    private double longitude;
    private double profundidade;
    private ArrayList<Leitura> leiturasSeguidoras = new ArrayList<>();
    private ArrayList<Leitura> leiturasContinuo = new ArrayList<>();
    private ArrayList<ArrayList<Leitura>> leiturasInstantaneas = new ArrayList<>();
    
   //A classe usuario é automaticamente o observador, quem loga , é o observador 1
    private Usuario observador;// Futuro: implentar uma entrada para Observador 2, que deve ter o cadastro 

      /**
     * Construtor principal para criar um objeto Censo completo.
     * O código do censo é gerado automaticamente de forma sequencial.     *
     * @param direcaoNavegacao A direção da navegação em graus (0-360°).
     * @param velocidadeNavegacao A velocidade da embarcação em nós.
     * @param velocidadeVento A velocidade do vento em nós.
     * @param direcaoVento A direção de origem do vento em graus(0-360°).
     * @param pressao A pressão atmosférica.
     * @param latitude A coordenada de latitude (ex: -31.4567).
     * @param longitude A coordenada de longitude (ex: -41.1234).
     * @param profundidade A profundidade local em metros.
     * @param observador O objeto Usuario que representa o observador logado.
     * @param leiturasSeguidoras Uma lista de leituras de aves seguidoras.
     * @param leiturasContinuo Uma lista de leituras do censo contínuo.
     * @param leiturasInstantaneas Uma lista de listas, onde cada lista interna representa uma das 10 sessões de leitura instantânea.
     */
    public Censo(double direcaoNavegacao, double velocidadeNavegacao, double velocidadeVento,
                 double direcaoVento, double pressao, double latitude, double longitude,
                 double profundidade, Usuario observador, ArrayList<Leitura> leiturasSeguidoras, ArrayList<Leitura> leiturasContinuo, ArrayList<ArrayList<Leitura>> leiturasInstantaneas) {
        this.codigo = proximoCodigo++;
        
        // dados coletados na cabine 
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
        this.observador = observador; 
        // dados coletados do tijupa
        this.leiturasSeguidoras = leiturasSeguidoras;
        this.leiturasContinuo = leiturasContinuo;        
        if (leiturasSeguidoras != null) {
            this.leiturasSeguidoras = leiturasSeguidoras;
        }
        if (leiturasContinuo != null) {
            this.leiturasContinuo = leiturasContinuo;
        }
        if (leiturasInstantaneas != null) {
            this.leiturasInstantaneas = leiturasInstantaneas;
        }      
    }
     
    // Getters---embora nao usado neste momento, acredito que é util ter apenas o getters destes dados .... futuramente para busca ?
    /**
     * Retorna o código único deste censo.
     * @return o código do censo.
     */
    public int getCodigo() {
        return codigo;
    }
    
    /**
     * Retorna o observador que registrou este censo.
     * @return o objeto Usuario do observador.
     */
     public Usuario getObservador() {
        return observador;
    }
     
     /**
     * Retorna a data que o censo foi realizado.
     * @return a data da orealização do censo
     */
    public LocalDate getData() {
        return data;
    }
    
    /**
     * Retorna horario que o censo foi realizado.
     * @return a hora da realização do censo
     */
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

    // Getters para as listas de especies 
    public ArrayList<Leitura> getLeiturasSeguidoras() {
        return leiturasSeguidoras; 
    }
    public ArrayList<Leitura> getLeiturasContinuo() { 
        return leiturasContinuo; 
    }

    public ArrayList<ArrayList<Leitura>> getLeiturasInstantaneas() {
        return leiturasInstantaneas;
    }
  
    //SETERS, mantive, mas nao tem tbm aplicação neste sistema, no caso poderia futuramente ter aplicaçãoo para ajustes de dados pelo ADMIN, em caso de anotaçoes equivocadas???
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
 
    /**
     * Atualiza os dados deste Censo com base nas informações de outro objeto Censo.
     * Metodo pra edição pois preserva o código, data,hora e
     * o status e o observador originais.     *
     * @param novosDados O objeto Censo contendo os novos dados a serem copiados.
     */
    public void setCenso(Censo novosDados) {
     // Não precisa do código, data ou hora  e observador , pois não são editáveis 
        this.direcaoNavegacao = novosDados.getDirecaoNavegacao();
        this.velocidadeNavegacao = novosDados.getVelocidadeNavegacao();
        this.velocidadeVento = novosDados.getVelocidadeVento();
        this.direcaoVento = novosDados.getDirecaoVento();
        this.pressao = novosDados.getPressao();
        this.latitude = novosDados.getLatitude();
        this.longitude = novosDados.getLongitude();
        this.profundidade = novosDados.getProfundidade();
        this.leiturasSeguidoras = new ArrayList<>(novosDados.getLeiturasSeguidoras());
        this.leiturasContinuo = new ArrayList<>(novosDados.getLeiturasContinuo());
        this.leiturasInstantaneas = new ArrayList<>(novosDados.getLeiturasInstantaneas());
        
    }

    /**
     * Retorna uma representação em String completa e formatada do objeto Censo
     * 
     *  @return Uma String multi-linha com todos os detalhes do censo.
     */
    // Aqui dava para melhorar ..... 
    @Override
    public String toString() {
        // Formatadores para deixar a data e hora em formato conhecido
        DateTimeFormatter formatadorData = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DateTimeFormatter formatadorHora = DateTimeFormatter.ofPattern("HH:mm:ss");
        
        StringBuilder sb = new StringBuilder();
        sb.append("============================================\n");
        sb.append("CENSO CODIGO: ").append(codigo).append("\n");
	if (observador != null) {
        sb.append("Observador: ").append(observador.getUsername()).append("\n");
    	}
        sb.append("============================================\n");
    if (data != null && hora != null) {
        sb.append("Data: ").append(data.format(formatadorData)).append("\n");
        sb.append("Hora: ").append(hora.format(formatadorHora)).append("\n");
    }
        sb.append("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~\n");
        sb.append("DADOS DE NAVEGACAO:\n");
        sb.append("  - Lat/Lon( ): ").append(latitude).append("/ ").append(longitude).append("\n");
        sb.append("  - Direcao/Velocidade Nav.: ").append(direcaoNavegacao).append("/ ").append(velocidadeNavegacao).append(" nos\n");
        sb.append("  - Direcao/Velocidade Vento: ").append(direcaoVento).append("/ ").append(velocidadeVento).append(" nos\n");
        sb.append("  - Pressao/Profundidade: ").append(pressao).append("/ ").append(profundidade).append("(m)\n");
        sb.append("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~\n");

        sb.append("=> AVES SEGUIDORAS:\n");
        if (leiturasSeguidoras.isEmpty()) {
            sb.append("  - Nenhuma ave registrada.\n");
        } else {
            for (Leitura l : leiturasSeguidoras) {
                
                sb.append("  - ").append(l.getEspecie()).append(": ").append(l.getContagem()).append("\n");
            }
        }
        
        sb.append("=> CENSO CONTINUO:\n");
        if (leiturasContinuo.isEmpty()) {
            sb.append("  - Nenhuma ave registrada.\n");
        } else {
            for (Leitura l : leiturasContinuo) {
                sb.append("  - ").append(l.getEspecie()).append(": ").append(l.getContagem()).append("\n");
            }
        }
        
   
     sb.append("CENSOS INSTANTANEOS:\n");
    if (leiturasInstantaneas.isEmpty()) {
        sb.append("  - Nenhuma sessão de leitura instantânea foi registrada.\n");
    } else {
        for (int i = 0; i < leiturasInstantaneas.size(); i++) {
            sb.append("  -Instantaneo ").append(i + 1).append(":\n");
            ArrayList<Leitura> leiturasDaSessao = leiturasInstantaneas.get(i);

            if (leiturasDaSessao.isEmpty()) {
                
                sb.append("    - Especie: NA, Contagem: 0\n");
            } else {
                for (Leitura l : leiturasDaSessao) {
                    sb.append("    - ").append(l.getEspecie()).append(": ").append(l.getContagem()).append(" aves\n");
                }
            }
        }
    }
    return sb.toString();
    }


    @Override
    public int hashCode() {
        return Objects.hash(codigo);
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
        final Censo other = (Censo) obj;
        return this.codigo == other.codigo;
    }
}