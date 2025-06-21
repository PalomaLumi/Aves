// view/Principal.java
package view;

import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.ArrayList;
import model.Censo;
import model.CensoDAO;
import model.Especies;
import model.EspeciesDAO;
import model.Leitura;
import model.Usuario;
import model.UsuarioDAO;
import model.Observador;
import model.ObservadorDAO;

/**
 * Classe principal para interação via console do sistema de registro de censo de aves marinhas.
 * Responsável por toda a entrada e saída de dados.
 * @author lumi
 */
public class Principal1 {

    // DAOs e Scanner como variáveis estáticas para serem acessíveis por todos os métodos da classe
    private static final Scanner scanner = new Scanner(System.in);
    private static final CensoDAO censoDAO = CensoDAO.getInstance();
    private static final EspeciesDAO especiesDAO = EspeciesDAO.getInstance();
    private static final UsuarioDAO usuarioDAO = UsuarioDAO.getInstance();
    private static final ObservadorDAO observadorDAO = ObservadorDAO.getInstance();

    public static void main(String[] args) {
        System.out.println("--- Registro de Censo de Aves Marinhas em Plataforma Embarcada ---");

        while (true) { // Loop principal da aplicação
            Observador observadorLogado = telaInicial(); // Mostra a tela de login/cadastro

            if (observadorLogado == null) {
                // Se o usuário escolher sair da tela de login, encerra a aplicação
                break;
            }

            // Se o login for bem-sucedido, entra no menu principal
            menuPrincipal(observadorLogado);
        }

        System.out.println("Saindo da aplicacao. Ate mais!");
        scanner.close();
    }

    /**
     * Exibe a tela inicial com opções de Login e Cadastro.
     * @return O Observador logado ou null se o usuário decidir sair.
     */
    private static Observador telaInicial() {
        while (true) {
            System.out.println("\n--- TELA INICIAL ---");
            System.out.println("1. Fazer Login");
            System.out.println("2. Cadastrar-se");
            System.out.println("0. Sair da Aplicacao");
            System.out.print("Escolha uma opcao: ");

            try {
                int opcao = scanner.nextInt();
                scanner.nextLine(); // Consumir a nova linha

                switch (opcao) {
                    case 1:
                        Observador obs = fazerLogin();
                        if (obs != null) {
                            return obs; // Login bem-sucedido, retorna o observador
                        }
                        // Se o login falhar, o loop continua
                        break;
                    case 2:
                        cadastrarNovoUsuario();
                        // Após o cadastro, o usuário será direcionado para o login
                        System.out.println("Cadastro realizado! Por favor, faca o login.");
                        break;
                    case 0:
                        return null; // Sinaliza para sair da aplicação
                    default:
                        System.out.println("Opcao invalida. Tente novamente.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Entrada invalida. Por favor, digite um numero.");
                scanner.nextLine(); // Limpa o buffer
            }
        }
    }

    /**
     * Gerencia o processo de login do usuário.
     * @return O Observador logado ou null se a autenticação falhar.
     */
    private static Observador fazerLogin() {
        System.out.println("\n--- LOGIN ---");
        System.out.print("Email (login): ");
        String email = scanner.nextLine();
        System.out.print("Senha: ");
        String senha = scanner.nextLine();

        Usuario usuarioAutenticado = usuarioDAO.autenticar(email, senha);

        if (usuarioAutenticado != null) {
            Observador observadorLogado = observadorDAO.buscar(usuarioAutenticado);
            if (observadorLogado != null) {
                System.out.println("Login bem-sucedido! Bem-vindo(a), " + observadorLogado.getNome() + "!");
                return observadorLogado;
            } else {
                System.out.println("Erro: Nao foi possivel encontrar um observador associado a este usuario.");
                return null;
            }
        } else {
            System.out.println("Email ou senha incorretos.");
            return null;
        }
    }


    /**
     * Exibe e gerencia o menu principal da aplicação após o login.
     * @param observadorLogado O observador que está com a sessão ativa.
     */
    private static void menuPrincipal(Observador observadorLogado) {
        boolean continuarNoMenu = true;
        while (continuarNoMenu) {
            System.out.println("\n--- MENU PRINCIPAL ---");
            System.out.println("1. Registrar novo censo");
            System.out.println("2. Listar todos os censos");
            System.out.println("3. Pesquisar censo por código");
            System.out.println("4. Editar censo");
            System.out.println("5. Excluir censo");
            System.out.println("6. Cancelar censo (Marcar como 'Cancelado')");
            System.out.println("7. Listar especies cadastradas");
            System.out.println("8. Cadastrar nova especie");
            System.out.println("9. Listar observadores cadastrados");
            System.out.println("10. Fazer Logout");
            System.out.print("Escolha uma opcao: ");

            int opcao = -1;
            try {
                opcao = scanner.nextInt();
                scanner.nextLine(); // Consumir a nova linha
            } catch (InputMismatchException e) {
                System.out.println("Entrada invalida. Por favor, digite um numero.");
                scanner.nextLine(); // Limpa o buffer
                continue;
            }

            switch (opcao) {
                case 1:
                    Censo novoCenso = coletarDadosCenso(observadorLogado); // Passa o observador logado
                    if (novoCenso != null) {
                        censoDAO.inserir(novoCenso);
                        System.out.println("Censo " + novoCenso.getCodigo() + " registrado com sucesso!");
                    } else {
                        System.out.println("Registro de censo cancelado ou com erros.");
                    }
                    break;
                case 2:
                  //  listarCensos();
                    break;
                case 3:
                    pesquisarCensoPorCodigo();
                    break;
                case 4:
                    editarCenso();
                    break;
                case 5:
                    excluirCenso();
                    break;
                case 6:
                    cancelarCenso();
                    break;
                case 7:
                    listarEspecies();
                    break;
                case 8:
                    cadastrarEspecie();
                    break;
                case 9:
                    listarObservadores();
                    break;
                case 10:
                    System.out.println("Logout realizado. Retornando a tela inicial.");
                    continuarNoMenu = false; // Sinaliza para sair do menu principal
                    break;
                default:
                    System.out.println("Opcao invalida. Tente novamente.");
            }
        }
    }


    /**
     * Coleta os dados para um novo censo via console.
     * @param observador O observador que está registrando o censo.
     * @return Um objeto Censo com os dados coletados, ou null se a coleta for cancelada.
     */
    private static Censo coletarDadosCenso(Observador observador) {
        try {
            System.out.println("\n--- Registrar Novo Censo ---");
            System.out.print("Direcao de Navegacao (°): ");
            double direcaoNavegacao = scanner.nextDouble();
            System.out.print("Velocidade de Navegacao (nós): ");
            double velocidadeNavegacao = scanner.nextDouble();
            System.out.print("Velocidade do Vento (nós): ");
            double velocidadeVento = scanner.nextDouble();
            System.out.print("Direcao do Vento (°): ");
            double direcaoVento = scanner.nextDouble();
            System.out.print("Pressao Atmosferica: ");
            double pressao = scanner.nextDouble();
            System.out.print("Latitude (ex: -3.4567): ");
            double latitude = scanner.nextDouble();
            System.out.print("Longitude (ex: -38.1234): ");
            double longitude = scanner.nextDouble();
            System.out.print("Profundidade (metros): ");
            double profundidade = scanner.nextDouble();
            scanner.nextLine(); // Consumir a nova linha
            ///--------------------
           
            // Coleta de leituras seguidoras
            Leitura seguidoras = null;
            System.out.print("Deseja registrar leitura de aves seguidoras? (s/n): ");
            if (scanner.nextLine().trim().equalsIgnoreCase("s")) {
                System.out.print("Especie (seguidoras): ");
                String especieSeg = scanner.nextLine();
                System.out.print("Contagem (seguidoras): ");
                int contagemSeg = scanner.nextInt();
                scanner.nextLine(); // Consumir a nova linha
                seguidoras = new Leitura(especieSeg, contagemSeg);
            }

            // Coleta de leituras continuas
            Leitura continuo = null;
            System.out.print("Deseja registrar leitura de aves continuas? (s/n): ");
            if (scanner.nextLine().trim().equalsIgnoreCase("s")) {
                System.out.print("Especie (continuo): ");
                String especieCont = scanner.nextLine();
                System.out.print("Contagem (continuo): ");
                int contagemCont = scanner.nextInt();
                scanner.nextLine(); // Consumir a nova linha
                continuo = new Leitura(especieCont, contagemCont);
            }

            // Coleta de leituras instantâneas (ate 10)
            Leitura[] instantaneo = new Leitura[10];
            for (int i = 0; i < 10; i++) {
                System.out.print("Deseja registrar leitura instantânea " + (i + 1) + "? (s/n): ");
                if (scanner.nextLine().trim().equalsIgnoreCase("s")) {
                    System.out.print("Especie (Instantânea " + (i + 1) + "): ");
                    String especieInst = scanner.nextLine();
                    System.out.print("Contagem (Instantânea " + (i + 1) + "): ");
                    int contagemInst = scanner.nextInt();
                    scanner.nextLine(); // Consumir a nova linha
                    instantaneo[i] = new Leitura(especieInst, contagemInst);
                } else {
                    instantaneo[i] = null; 
                }
            }

           
            ///---------------
            
            
            
            
//            Leitura seguidoras = coletarLeitura("seguidoras");
//            Leitura continuo = coletarLeitura("continuas");
//
//            Leitura[] instantaneo = new Leitura[10];
//            for (int i = 0; i < 10; i++) {
//                System.out.print("Deseja registrar leitura instantânea " + (i + 1) + "? (s/n): ");
//                if (scanner.nextLine().trim().equalsIgnoreCase("s")) {
//                    instantaneo[i] = coletarLeitura("Instantânea " + (i + 1));
//                } else {
//                    instantaneo[i] = null;
//                }
//            }
//;
            Censo censo = new Censo(direcaoNavegacao, velocidadeNavegacao, velocidadeVento, direcaoVento,
                                    pressao, latitude, longitude, profundidade,
                                    seguidoras, continuo);
            censo.setInstantaneo(instantaneo);
            censo.setObservador(observador); // **ALTERAÇÃO IMPORTANTE: Associa o observador ao censo**

            return censo;

        } catch (InputMismatchException e) {
            System.out.println("Erro de entrada: Por favor, digite um numero valido para os campos numericos.");
            scanner.nextLine(); // Limpa o buffer
            return null;
        }
    }

    /**
     * Método auxiliar para coletar dados de uma leitura.
     * @param tipoLeitura O nome do tipo de leitura (ex: "seguidoras").
     * @return Um objeto Leitura ou null.
     */
    private static Leitura coletarLeitura(String tipoLeitura) {
        System.out.print("Especie (" + tipoLeitura + "): ");
        String especie = scanner.nextLine();
        System.out.print("Contagem (" + tipoLeitura + "): ");
        int contagem = scanner.nextInt();
        scanner.nextLine(); // Consumir a nova linha
        return new Leitura(especie, contagem);
    }

    /**
     * Lista todos os censos registrados.
     */
    private static void listarCensos() {
        ArrayList<Censo> censos = censoDAO.listar();
        if (censos.isEmpty()) {
            System.out.println("Nenhum censo registrado.");
        } else {
            System.out.println("\n--- Censos Registrados ---");
            for (Censo c : censos) {
                System.out.println(c); // O toString do Censo já mostra o nome do observador
            }
        }
    };

    /**
     * Pesquisa e exibe um censo pelo seu código.
     */
    private static void pesquisarCensoPorCodigo() {
        System.out.print("Digite o código do censo a pesquisar: ");
        try {
            int cod = scanner.nextInt();
            scanner.nextLine(); // Consumir a nova linha
            Censo censo = censoDAO.PesquisarByCod(cod);
            if (censo != null) {
                System.out.println("Censo encontrado:\n" + censo);
            } else {
                System.out.println("Censo com código " + cod + " nao encontrado.");
            }
        } catch (InputMismatchException e) {
            System.out.println("Entrada invalida. Digite um numero inteiro para o código.");
            scanner.nextLine(); // Limpa o buffer
        }
    }

    /**
     * Edita um censo existente.
     */
    private static void editarCenso() {
         System.out.print("Digite o código do censo a editar: ");
        try {
            int cod = scanner.nextInt();
            scanner.nextLine();
            Censo censoExistente = censoDAO.PesquisarByCod(cod);
            if (censoExistente == null) {
                System.out.println("Censo com código " + cod + " nao encontrado.");
                return;
            }

            System.out.println("Editando Censo Código: " + cod);
            System.out.println("Deixe em branco para manter o valor atual.");

            // Exemplo de edição de um campo. Pode ser expandido para outros.
            System.out.print("Nova Direcao de Navegacao (" + censoExistente.getDirecaoNavegacao() + "): ");
            String novaDirecaoStr = scanner.nextLine();
            if (!novaDirecaoStr.isBlank()) {
                censoExistente.setDirecaoNavegacao(Double.parseDouble(novaDirecaoStr));
                System.out.println("Direção de navegação atualizada.");
            }
            
            // Aqui você pode adicionar a lógica para editar outros campos...

            System.out.println("Censo " + cod + " atualizado.");

        } catch (InputMismatchException | NumberFormatException e) {
            System.out.println("Entrada invalida. Verifique os dados digitados.");
            scanner.nextLine();
        }
    }

    /**
     * Exclui um censo existente.
     */
    private static void excluirCenso() {
        System.out.print("Digite o código do censo a excluir: ");
        try {
            int cod = scanner.nextInt();
            scanner.nextLine();
            Censo censoParaExcluir = censoDAO.PesquisarByCod(cod);
            if (censoParaExcluir == null) {
                System.out.println("Censo com código " + cod + " nao encontrado.");
                return;
            }

            System.out.print("Tem certeza que deseja excluir o censo " + cod + "? (s/n): ");
            String confirm = scanner.nextLine().trim().toLowerCase();
            if (confirm.equals("s")) {
                if (censoDAO.excluir(censoParaExcluir)) {
                    System.out.println("Censo " + cod + " excluido com sucesso!");
                } else {
                    System.out.println("Erro ao excluir censo " + cod + ".");
                }
            } else {
                System.out.println("Exclusao cancelada.");
            }
        } catch (InputMismatchException e) {
            System.out.println("Código invalido. Digite um numero inteiro.");
            scanner.nextLine();
        }
    }

    /**
     * Cancela um censo (marca como "Cancelado").
     */
    private static void cancelarCenso() {
         System.out.print("Digite o código do censo a cancelar: ");
        try {
            int cod = scanner.nextInt();
            scanner.nextLine();
            if (censoDAO.cancelarCenso(cod)) {
                System.out.println("Censo " + cod + " cancelado com sucesso!");
            } else {
                 System.out.println("Censo com código " + cod + " nao encontrado ou já cancelado.");
            }
        } catch (InputMismatchException e) {
            System.out.println("Código invalido. Digite um numero inteiro.");
            scanner.nextLine();
        }
    }


    /**
     * Lista todas as especies cadastradas.
     */
    private static void listarEspecies() {
        ArrayList<Especies> especies = especiesDAO.getEspeciesCadastradas();
        if (especies.isEmpty()) {
            System.out.println("Nenhuma especie cadastrada.");
        } else {
            System.out.println("\n--- Especies Cadastradas ---");
            for (Especies e : especies) {
                System.out.println(e);
            }
        }
    }

    /**
     * Cadastra uma nova especie.
     */
    private static void cadastrarEspecie() {
        System.out.println("\n--- Cadastrar Nova Especie ---");
        System.out.print("Nome Cientifico: ");
        String nomeCientifico = scanner.nextLine();
        System.out.print("Nome Popular: ");
        String nomePopular = scanner.nextLine();
        System.out.print("Limite Norte (Latitude): ");
        double limiteN = scanner.nextDouble();
        System.out.print("Limite Sul (Latitude): ");
        double limiteS = scanner.nextDouble();
        scanner.nextLine();

        Especies novaEspecie = new Especies(nomeCientifico, nomePopular, limiteN, limiteS);
        especiesDAO.inserir(novaEspecie);
        System.out.println("Especie '" + nomePopular + "' cadastrada com sucesso!");
    }

    /**
     * Cadastra um novo usuario e observador.
     */
    private static void cadastrarNovoUsuario() {
        System.out.println("\n--- Cadastro de Novo Usuario ---");
        System.out.print("Informe seu nome completo: ");
        String nome = scanner.nextLine();
        System.out.print("Informe a instituicao a que pertence: ");
        String instituicao = scanner.nextLine();

        int experiencia = 0;
        while (true) { // Loop para garantir que a entrada seja um número válido
            try {
                System.out.print("Informe os anos de experiencia em observacao: ");
                experiencia = scanner.nextInt();
                scanner.nextLine(); // Consome o \n deixado pelo nextInt()
                if (experiencia >= 0) {
                    break; // Sai do loop se a experiência for um número válido (0 ou mais)
                } else {
                    System.out.println("Erro: A experiencia nao pode ser um numero negativo.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Entrada invalida. Por favor, digite um numero inteiro para os anos de experiencia.");
                scanner.nextLine(); // Limpa o buffer do scanner em caso de erro
            }
        }
        
        String email;
        while (true) {
            System.out.print("Informe seu email (sera seu login): ");
            email = scanner.nextLine();
            if (usuarioDAO.buscar(email) == null) {
                break; // Email válido e não existente
            }
            System.out.println("Erro: Email ja cadastrado. Por favor, use outro email.");
        }

        String senha;
        while (true) {
            System.out.print("Informe sua senha: ");
            String senha1 = scanner.nextLine();
            System.out.print("Confirme sua senha: ");
            String senha2 = scanner.nextLine();
            if (senha1.equals(senha2)) {
                senha = senha1;
                break; // Senhas coincidem
            }
            System.out.println("Senhas nao coincidem. Tente novamente.");
        }

        Usuario novoUsuario = new Usuario(email, senha);
        usuarioDAO.inserir(novoUsuario);

        Observador novoObservador = new Observador(nome, novoUsuario, instituicao, experiencia);
        observadorDAO.inserir(novoObservador);

        System.out.println("Cadastro de usuario e observador realizado com sucesso!");
    }

    /**
     * Lista todos os observadores cadastrados.
     */
    private static void listarObservadores() {
        ArrayList<Observador> observadores = observadorDAO.listar();
        if (observadores.isEmpty()) {
            System.out.println("Nenhum observador cadastrado.");
        } else {
            System.out.println("\n--- Observadores Cadastrados ---");
            for (Observador obs : observadores) {
                System.out.println(obs);
            }
        }
    }
}