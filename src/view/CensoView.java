/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;
import java.io.IOException;
import java.util.concurrent.TimeUnit; 
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;
import model.Censo;
import model.Especies;
import model.Leitura;
import model.Usuario;

/**
 * Classe responsavel pela interacao com o usuario (console).
 * Exibe menus, solicita dados e mostra resultados.
 * Nao contem nenhuma regra de negocio ou acesso direto ao DAO.
 *  @author lumi
 */
public class CensoView {
    private final Scanner scanner;

    public CensoView() {
        this.scanner = new Scanner(System.in);
    }

    /**
     * Exibe o menu principal de opcoes e captura a escolha do usuario.
     * @return O numero da opcao escolhida, ou -1 se a entrada for invalida.
     */
    public int exibirMenuPrincipal() {
        System.out.println("\n--- MENU PRINCIPAL ---");
        System.out.println("1. Registrar novo censo");
        System.out.println("2. Listar todos os censos");
        System.out.println("3. Pesquisar censo por codigo");
        System.out.println("4. Editar censo");
        System.out.println("5. Excluir censo");
        //System.out.println("6. Cancelar censo");
        System.out.println("7. Listar especies pre-cadastradas");
        System.out.println("0. Sair");
        System.out.print("Escolha uma opcao: ");
        try {
            int opcao = scanner.nextInt();
            scanner.nextLine(); // Limpa o buffer
            return opcao;
        } catch (InputMismatchException e) {
            scanner.nextLine(); // Limpa o buffer em caso de erro
            return -1; // Retorna uma opcao invalida
        }
    }

    /**
     * Exibe uma lista de censos formatada no console.
     * @param censos A lista de objetos Censo a ser exibida.
     */
    public void exibirListaDeCensos(ArrayList<Censo> censos) {
        System.out.println("\n--- Lista de Censos Registrados ---");
        if (censos == null || censos.isEmpty()) {
            System.out.println("Nenhum censo registrado.");
        } else {
            for (Censo censo : censos) {
                System.out.println(censo); // Usa o toString() customizado do Censo
                System.out.println("----------------------------------------");
            }
        }
    }

    /**
     * Exibe os detalhes de um unico censo.
     * @param censo O objeto Censo a ser exibido.
     */
    public void exibirCenso(Censo censo) {
        if (censo != null) {
            System.out.println("Censo encontrado:");
            System.out.println(censo);
        } else {
            System.out.println("Censo nao encontrado.");
        }
    }
    
    /**
     * Exibe uma mensagem e solicita um codigo numerico.
     * @param mensagem A mensagem a ser exibida para o usuario.
     * @return O codigo inserido, ou -1 se a entrada for invalida.
     */
    public int solicitarCodigo(String mensagem) {
        System.out.print(mensagem);
        try {
            int codigo = scanner.nextInt();
            scanner.nextLine(); // Limpa o buffer
            return codigo;
        } catch (InputMismatchException e) {
            scanner.nextLine(); // Limpa o buffer
            return -1;
        }
    }

    /**
     * Exibe uma mensagem generica no console.
     * @param mensagem A mensagem a ser exibida.
     */
    public void exibirMensagem(String mensagem) {
        System.out.println(mensagem);
    }
    
    /**
     * Fecha o recurso do Scanner. Deve ser chamado ao final do programa.
     */
    public void fecharScanner() {
        if (scanner != null) {
            scanner.close();
        }
    }
    
    /**
     * Orquestra a complexa tarefa de coletar todos os dados para um novo censo.
     * @param observadorLogado O usuario que esta criando o censo, para associa-lo corretamente.
     * @return Um objeto Censo preenchido, ou null se a coleta falhar ou for cancelada.
     */
    public Censo coletarDadosCenso(Usuario observadorLogado) {
        try {
            System.out.print("Direcao de navegacao (graus): ");
            double direcaoNavegacao = scanner.nextDouble();
            System.out.print("Velocidade de navegacao (nos): ");
            double velocidadeNavegacao = scanner.nextDouble();
            System.out.print("Velocidade do Vento (nos): ");
            double velocidadeVento = scanner.nextDouble();
            System.out.print("Direcao do Vento (graus): ");
            double direcaoVento = scanner.nextDouble();
            System.out.print("Pressao (atmosferica): ");
            double pressao = scanner.nextDouble();
            System.out.print("Latitude (ex: -3.4567): ");
            double latitude = scanner.nextDouble();
            System.out.print("Longitude (ex: -38.1234): ");
            double longitude = scanner.nextDouble();
            System.out.print("Profundidade (metros): ");
            double profundidade = scanner.nextDouble();
            scanner.nextLine(); // Limpa o buffer

            // Delega a coleta de cada tipo de leitura para os metodos auxiliares
            ArrayList<Leitura> leiturasSeguidoras = coletarLeiturasSemTimer("Seguidoras");
            //ArrayList<Leitura> leiturasContinuo = coletarLeiturasComTimer("Censo Continuo", 10,TimeUnit.MINUTES);
            ArrayList<Leitura> leiturasContinuo = coletarLeiturasComTimer("Censo Continuo", 5,TimeUnit.SECONDS);// apenas para testar 
            
            
            ArrayList<Leitura> leiturasInstantaneasTotal = new ArrayList<>();
            System.out.println("\n->>> PREPARANDO PARA AS 10 LEITURAS INSTANTANEAS DE 1 MINUTO <<<-");
            for (int i = 1; i <= 10; i++) {
                System.out.println("\nPressione ENTER para iniciar a Leitura Instantanea " + i + "/10...");
                //scanner.nextLine();
                //ArrayList<Leitura> leiturasDoMinuto = coletarLeiturasComTimer("Leitura Instantanea " + i + "/10", 1,TimeUnit.MINUTES):
                ArrayList<Leitura> leiturasDoMinuto = coletarLeiturasComTimer("Leitura Instantanea " + i + "/10", 5,TimeUnit.SECONDS);
              
                
                leiturasInstantaneasTotal.addAll(leiturasDoMinuto);
            }
            
            System.out.println("\n-X- FIM DE TODAS AS LEITURAS -X-");

            // Retorna o objeto Censo completo, incluindo o observador que o criou
            return new Censo(direcaoNavegacao, velocidadeNavegacao, velocidadeVento, direcaoVento, pressao, latitude, longitude, profundidade,  observadorLogado,leiturasSeguidoras, leiturasContinuo, leiturasInstantaneasTotal);

        } catch (InputMismatchException e) {
            exibirMensagem("Erro de entrada: Por favor, digite um numero valido para os campos numericos.");
            scanner.nextLine(); 
            return null;
        }
    }

    // Metodo auxiliar privado para leituras sem timer
    private ArrayList<Leitura> coletarLeiturasSemTimer(String tipoLeitura) {
        ArrayList<Leitura> leituras = new ArrayList<>();
        System.out.println("\n->> Leitura de Aves (" + tipoLeitura + ") <<-");
        System.out.println("(Digite 'fim' no nome da especie para finalizar esta leitura)");
        while (true) {
            System.out.print("Nome da especie: ");
            String especie = scanner.nextLine();
            if (especie.equalsIgnoreCase("fim")) break;
            System.out.print("Contagem para '" + especie + "': ");
            int contagem = scanner.nextInt();
            scanner.nextLine();
            leituras.add(new Leitura(especie, contagem));
        }
        return leituras;
    }

   
    private ArrayList<Leitura> coletarLeiturasComTimer(String tipoLeitura, long duracao, TimeUnit unit) {
        ArrayList<Leitura> leituras = new ArrayList<>();
        long duracaoMillis = unit.toMillis(duracao);
        long startTime = System.currentTimeMillis();

        System.out.println("\n->>>> INICIANDO " + tipoLeitura + " (" + duracao + " minuto)");
        System.out.println("Pode comecar a digitar as especies. Digite 'fim' para terminar antes do tempo.");
        System.out.print("Proxima especie: ");

        while (System.currentTimeMillis() - startTime < duracaoMillis) {
            try {
                if (System.in.available() > 0) {
                    String especie = scanner.nextLine();
                    if (especie.equalsIgnoreCase("fim")) {
                        System.out.println("Leitura finalizada pelo usuario.");
                        break;
                    }
                    System.out.print("Contagem para '" + especie + "': ");
                    int contagem = scanner.nextInt();
                    scanner.nextLine();
                    leituras.add(new Leitura(especie, contagem));
                    System.out.print("Proxima especie: ");
                }
                Thread.sleep(100); // Pausa para nao sobrecarregar a CPU
            } catch (IOException | InterruptedException e) {
                exibirMensagem("Ocorreu um erro durante a coleta: " + e.getMessage());
                break;
            } catch (InputMismatchException e) {
                 exibirMensagem("X ERRO: Contagem invalida. Por favor, insira um numero.");
                 scanner.nextLine(); // Limpa o buffer
                 System.out.print("Proxima especie: ");
            }
        }
        
        if (System.currentTimeMillis() - startTime >= duracaoMillis) {
            System.out.println("\n\n--X-- TEMPO ESGOTADO para " + tipoLeitura + "! --X--");
        }
        return leituras;
    }
    
public void exibirListaDeEspecies(ArrayList<Especies> listaDeEspecies) {
    System.out.println("\n~~~~ Lista de Especies Conhecidas ~~~~");
    if (listaDeEspecies == null || listaDeEspecies.isEmpty()) {
        System.out.println("Nenhuma especie cadastrada.");
        return;
    }
    
    int contador = 1;
    // O loop agora percorre objetos Especies
    for (Especies especie : listaDeEspecies) {
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        System.out.println("Especie #" + contador++);
        // Usamos os getters para exibir cada informacao
        System.out.println("  -> Nome Comum: " + especie.getNomeCientifico());
        System.out.println("  -> Nome Cientifico: " + especie.getNomePopular());
        System.out.println("  -> Status de Conservacao: " + especie.getLimiteN()); 
        System.out.println("  -> Status de Conservacao: " + especie.getLimiteS());
        
        
    }
    System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
}
}