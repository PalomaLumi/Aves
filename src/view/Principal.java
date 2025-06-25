// view/Principal.java
package view;

import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.ArrayList; // Importar para listar
import model.Censo;
import model.CensoDAO;
import model.Especies; // Importar Especies
import model.EspeciesDAO;
import model.Leitura;
import model.Usuario; // Importar Usuario
import model.UsuarioDAO; // Importar UsuarioDAO
import model.Observador; // Importar Observador
import model.ObservadorDAO; // Importar ObservadorDAO

import control.CensoControler;
import control.UsuarioControler;
import model.Usuario;

public class Principal {
    public static void main(String[] args) {
        System.out.println("--- Sistema de Registro de Censo de Aves Marinhas ---");
        
        // 1. Inicia o processo de login
        UsuarioController usuarioController = new UsuarioController();
        Usuario usuarioAutenticado = usuarioController.autenticar();
        
        // 2. Se o login foi um sucesso, inicia o sistema principal
        if (usuarioAutenticado != null) {
            CensoController censoController = new CensoController(usuarioAutenticado);
            censoController.iniciar();
        }
        
        System.out.println("Programa finalizado.");
    }
}

/**
 * Classe principal para interacao via console do sistema de registro de censo de aves marinhas.
 * Responsavel por toda a entrada e saida de dados.
 * * @author lumi   
 */
//public class Principal {
//    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//        CensoDAO censoDAO = CensoDAO.getInstance(); 
//        EspeciesDAO especiesDAO = EspeciesDAO.getInstance(); 
//        UsuarioDAO usuarioDAO = UsuarioDAO.getInstance(); // Instancia o DAO de usuarios
//        ObservadorDAO observadorDAO = ObservadorDAO.getInstance(); // Instancia o DAO de observadores
//
//        System.out.println("---  Registro de Censo de Aves Marinhas em Plataforma Embarcada  ---");
//
//        Observador observadorLogado = null;
//
//        // Loop de Login
//        while (observadorLogado == null) {
//            
//            System.out.println("\n--- Jah possui cadastro?---");
//            String resposta = scanner.nextLine().trim().toLowerCase();
//             if (resposta.equals("n")) {
//                    cadastrarNovoUsuario(scanner, usuarioDAO, observadorDAO);
//                    System.out.println("\n--- LOGIN ---");
//                    System.out.print("Email (login): ");
//                    String email = scanner.nextLine();
//                    System.out.print("Senha: ");
//                    String senha = scanner.nextLine(); 
//            }
//                    System.out.println("\n--- LOGIN ---");
//                    System.out.print("Email (login): ");
//                    String email = scanner.nextLine();
//                    System.out.print("Senha: ");
//                    String senha = scanner.nextLine();           
//                      
//           
//            Usuario usuarioAutenticado = usuarioDAO.autenticar(email, senha);
//
//            if (usuarioAutenticado != null) {
//                observadorLogado = observadorDAO.buscar(usuarioAutenticado); // Busca o observador pelo objeto Usuario
//                if (observadorLogado != null) {
//                    System.out.println("Login bem-sucedido! Bem-vindo(a), " + observadorLogado.getNome() + "!");
//                } else {
//                    System.out.println("Erro: Nao foi possivel encontrar um observador associado a este usuario. Tente novamente.");
//                    usuarioAutenticado = null; // Reinicia o processo de login
//                }
//            } else {
//                System.out.println("Email ou senha incorretos. Tente novamente.");
//                
//                }
//            }
//        }
//        
//       
//
//        // Loop principal do menu
//        while (true) {
//            System.out.println("\n--- MENU ---");
//            System.out.println("1. Registrar novo censo");
//            System.out.println("2. Listar todos os censos");
//            System.out.println("3. Pesquisar censo por código");
//            System.out.println("4. Editar censo");
//            System.out.println("5. Excluir censo");
//            System.out.println("6. Cancelar censo (Marcar como 'Cancelado')");
//            System.out.println("7. Listar especies cadastradas");
//            System.out.println("8. Cadastrar nova especie"); // Nova opcao
//            System.out.println("9. Listar observadores cadastrados"); // Nova opcao
//            System.out.println("10. Fazer Logout"); // Nova opcao
//            System.out.println("0. Sair da aplicacao");
//            System.out.print("Escolha uma opcao: ");
//
//            int opcao = -1;
//            try {
//                opcao = scanner.nextInt();
//                scanner.nextLine(); // Consumir a nova linha
//            } catch (InputMismatchException e) {
//                System.out.println("Entrada invalida. Por favor, digite um numero.");
//                scanner.nextLine(); // Limpa o buffer
//                continue;
//            }
//
//            switch (opcao) {
//                case 1:
//                    Censo novoCenso = coletarDadosCenso(scanner);
//                    if (novoCenso != null) {
//                        censoDAO.inserir(novoCenso);
//                        System.out.println("Censo " + novoCenso.getCodigo() + " registrado com sucesso!");
//                    } else {
//                        System.out.println("Registro de censo cancelado ou com erros.");
//                    }
//                    break;
//                case 2:
//                    listarCensos(censoDAO);
//                    break;
//                case 3:
//                    pesquisarCensoPorCodigo(scanner, censoDAO);
//                    break;
//                case 4:
//                    editarCenso(scanner, censoDAO);
//                    break;
//                case 5:
//                    excluirCenso(scanner, censoDAO);
//                    break;
//                case 6:
//                    cancelarCenso(scanner, censoDAO);
//                    break;
//                case 7:
//                    listarEspecies(especiesDAO);
//                    break;
//                case 8:
//                    cadastrarEspecie(scanner, especiesDAO);
//                    break;
//                case 9:
//                    listarObservadores(observadorDAO);
//                    break;
//                case 10:
//                    observadorLogado = null; // Desloga
//                    System.out.println("Logout realizado. Retornando a tela de login.");
//                    // Reinicia o loop de login
//                    while (observadorLogado == null) {
//                        System.out.println("\n--- LOGIN ---");
//                        System.out.print("Email (login): ");
//                        String email = scanner.nextLine();
//                        System.out.print("Senha: ");
//                        String senha = scanner.nextLine();
//
//                        Usuario usuarioAutenticado = usuarioDAO.autenticar(email, senha);
//
//                        if (usuarioAutenticado != null) {
//                            observadorLogado = observadorDAO.buscar(usuarioAutenticado);
//                            if (observadorLogado != null) {
//                                System.out.println("Login bem-sucedido! Bem-vindo(a), " + observadorLogado.getNome() + "!");
//                            } else {
//                                System.out.println("Erro: Nao foi possivel encontrar um observador associado a este usuario. Tente novamente.");
//                                usuarioAutenticado = null;
//                            }
//                        } else {
//                            System.out.println("Email ou senha incorretos. Tente novamente.");
//                            System.out.print("Deseja cadastrar um novo usuario? (s/n): ");
//                            String resposta = scanner.nextLine().trim().toLowerCase();
//                            if (resposta.equals("s")) {
//                                cadastrarNovoUsuario(scanner, usuarioDAO, observadorDAO);
//                            }
//                        }
//                    }
//                    break; // Sai do switch, continua o loop principal com o novo login
//                case 0:
//                    System.out.println("Saindo da aplicacao. Ate mais!");
//                    scanner.close();
//                    return; // Sai do programa
//                default:
//                    System.out.println("Opcao invalida. Tente novamente.");
//            }
//        }
//    }
//
//    /**
//     * Coleta os dados para um novo censo via console.
//     * @param scanner O objeto Scanner para leitura de entrada.
//     * @return Um objeto Censo com os dados coletados, ou null se a coleta for cancelada ou houver erro.
//     */
//    private static Censo coletarDadosCenso(Scanner scanner) {
//        try {
//            System.out.println("\n--- Registrar Novo Censo ---");
//            System.out.print("Direcao de Navegacao (°): ");
//            double direcaoNavegacao = scanner.nextDouble();
//            System.out.print("Velocidade de Navegacao (nós): ");
//            double velocidadeNavegacao = scanner.nextDouble();
//            System.out.print("Velocidade do Vento (nós): ");
//            double velocidadeVento = scanner.nextDouble();
//            System.out.print("Direcao do Vento (°): ");
//            double direcaoVento = scanner.nextDouble();
//            System.out.print("Pressao Atmosferica: ");
//            double pressao = scanner.nextDouble();
//            System.out.print("Latitude (ex: -3.4567): ");
//            double latitude = scanner.nextDouble();
//            System.out.print("Longitude (ex: -38.1234): ");
//            double longitude = scanner.nextDouble();
//            System.out.print("Profundidade (metros): ");
//            double profundidade = scanner.nextDouble();
//            scanner.nextLine(); // Consumir a nova linha
//
//            // Coleta de leituras seguidoras
//            Leitura seguidoras = null;
//            System.out.print("Deseja registrar leitura de aves seguidoras? (s/n): ");
//            if (scanner.nextLine().trim().equalsIgnoreCase("s")) {
//                System.out.print("Especie (seguidoras): ");
//                String especieSeg = scanner.nextLine();
//                System.out.print("Contagem (seguidoras): ");
//                int contagemSeg = scanner.nextInt();
//                scanner.nextLine(); // Consumir a nova linha
//                seguidoras = new Leitura(especieSeg, contagemSeg);
//            }
//
//            // Coleta de leituras continuas
//            Leitura continuo = null;
//            System.out.print("Deseja registrar leitura de aves continuas? (s/n): ");
//            if (scanner.nextLine().trim().equalsIgnoreCase("s")) {
//                System.out.print("Especie (continuo): ");
//                String especieCont = scanner.nextLine();
//                System.out.print("Contagem (continuo): ");
//                int contagemCont = scanner.nextInt();
//                scanner.nextLine(); // Consumir a nova linha
//                continuo = new Leitura(especieCont, contagemCont);
//            }
//
//            // Coleta de leituras instantâneas (ate 10)
//            Leitura[] instantaneo = new Leitura[10];
//            for (int i = 0; i < 10; i++) {
//                System.out.print("Deseja registrar leitura instantânea " + (i + 1) + "? (s/n): ");
//                if (scanner.nextLine().trim().equalsIgnoreCase("s")) {
//                    System.out.print("Especie (Instantânea " + (i + 1) + "): ");
//                    String especieInst = scanner.nextLine();
//                    System.out.print("Contagem (Instantânea " + (i + 1) + "): ");
//                    int contagemInst = scanner.nextInt();
//                    scanner.nextLine(); // Consumir a nova linha
//                    instantaneo[i] = new Leitura(especieInst, contagemInst);
//                } else {
//                    instantaneo[i] = null; 
//                }
//            }
//
//            // Cria e retorna o objeto Censo
//            Censo censo = new Censo(direcaoNavegacao, velocidadeNavegacao, velocidadeVento, direcaoVento,
//                                    pressao, latitude, longitude, profundidade,
//                                    seguidoras, continuo);
//            censo.setInstantaneo(instantaneo);
//            return censo;
//
//        } catch (InputMismatchException e) {
//            System.out.println("Erro de entrada: Por favor, digite um numero valido para os campos numericos.");
//            scanner.next(); // Limpa o buffer do scanner
//            return null;
//        } catch (Exception e) {
//            System.out.println("Ocorreu um erro inesperado ao coletar os dados: " + e.getMessage());
//            return null;
//        }
//    }
//
//    /**
//     * Lista todos os censos registrados.
//     * @param censoDAO O DAO de censos para obter a lista.
//     */
//    private static void listarCensos(CensoDAO censoDAO) {
//        ArrayList<Censo> censos = censoDAO.listar();
//        if (censos.isEmpty()) {
//            System.out.println("Nenhum censo registrado.");
//        } else {
//            System.out.println("\n--- Censos Registrados ---");
//            for (Censo c : censos) {
//                System.out.println(c);
//            }
//        }
//    }
//
//    /**
//     * Pesquisa e exibe um censo pelo seu código.
//     * @param scanner O objeto Scanner para leitura de entrada.
//     * @param censoDAO O DAO de censos para realizar a pesquisa.
//     */
//    private static void pesquisarCensoPorCodigo(Scanner scanner, CensoDAO censoDAO) {
//        System.out.print("Digite o código do censo a pesquisar: ");
//        try {
//            int cod = scanner.nextInt();
//            scanner.nextLine(); // Consumir a nova linha
//            Censo censo = censoDAO.PesquisarByCod(cod);
//            if (censo != null) {
//                System.out.println("Censo encontrado:\n" + censo);
//            } else {
//                System.out.println("Censo com código " + cod + " nao encontrado.");
//            }
//        } catch (InputMismatchException e) {
//            System.out.println("Entrada invalida. Digite um numero inteiro para o código.");
//            scanner.nextLine(); // Limpa o buffer
//        }
//    }
//
//    /**
//     * Edita um censo existente.
//     * @param scanner O objeto Scanner para leitura de entrada.
//     * @param censoDAO O DAO de censos para realizar a edicao.
//     */
//    private static void editarCenso(Scanner scanner, CensoDAO censoDAO) {
//        System.out.print("Digite o código do censo a editar: ");
//        try {
//            int cod = scanner.nextInt();
//            scanner.nextLine(); // Consumir a nova linha
//            Censo censoExistente = censoDAO.PesquisarByCod(cod);
//            if (censoExistente == null) {
//                System.out.println("Censo com código " + cod + " nao encontrado para edicao.");
//                return;
//            }
//
//            System.out.println("Editando Censo Código: " + cod);
//            System.out.println("Dados atuais: " + censoExistente);
//
//            // Coletar novos dados (simples, para evitar repeticao da coleta completa)
//            // Para uma edicao robusta, poderia-se iterar sobre os campos ou usar uma abordagem GUI
//            System.out.print("Nova Direcao de Navegacao (" + censoExistente.getDirecaoNavegacao() + "): ");
//            double novaDirecaoNavegacao = scanner.nextDouble();
//            scanner.nextLine(); // Consumir nova linha
//
//            // Cria um novo objeto Censo com os dados atualizados (mantendo os nao alterados)
//            Censo novosDados = new Censo(cod, censoExistente.getData(), censoExistente.getHora(),
//                                         novaDirecaoNavegacao, censoExistente.getVelocidadeNavegacao(),
//                                         censoExistente.getVelocidadeVento(), censoExistente.getDirecaoVento(),
//                                         censoExistente.getPressao(), censoExistente.getLatitude(),
//                                         censoExistente.getLongitude(), censoExistente.getProfundidade(),
//                                         censoExistente.getSeguidoras(), censoExistente.getContinuo(),
//                                         censoExistente.getInstantaneo(), censoExistente.getStatusCenso());
//
//            boolean sucesso = censoDAO.editar(cod, novosDados);
//            if (sucesso) {
//                System.out.println("Censo " + cod + " editado com sucesso!");
//            } else {
//                System.out.println("Erro ao editar censo " + cod + ".");
//            }
//        } catch (InputMismatchException e) {
//            System.out.println("Entrada invalida. Verifique os dados digitados.");
//            scanner.nextLine(); // Limpa o buffer
//        } catch (Exception e) {
//            System.out.println("Ocorreu um erro inesperado durante a edicao: " + e.getMessage());
//            e.printStackTrace();
//        }
//    }
//
//    /**
//     * Exclui um censo existente.
//     * @param scanner O objeto Scanner para leitura de entrada.
//     * @param censoDAO O DAO de censos para realizar a exclusao.
//     */
//    private static void excluirCenso(Scanner scanner, CensoDAO censoDAO) {
//        System.out.print("Digite o código do censo a excluir: ");
//        try {
//            int cod = scanner.nextInt();
//            scanner.nextLine(); // Consumir a nova linha
//            Censo censoParaExcluir = censoDAO.PesquisarByCod(cod);
//            if (censoParaExcluir == null) {
//                System.out.println("Censo com código " + cod + " nao encontrado para exclusao.");
//                return;
//            }
//
//            System.out.print("Tem certeza que deseja excluir o censo " + cod + "? (s/n): ");
//            String confirm = scanner.nextLine().trim().toLowerCase();
//            if (confirm.equals("s")) {
//                boolean sucesso = censoDAO.excluir(censoParaExcluir);
//                if (sucesso) {
//                    System.out.println("Censo " + cod + " excluido com sucesso!");
//                } else {
//                    System.out.println("Erro ao excluir censo " + cod + ".");
//                }
//            } else {
//                System.out.println("Exclusao cancelada.");
//            }
//        } catch (InputMismatchException e) {
//            System.out.println("Código invalido. Digite um numero inteiro.");
//            scanner.nextLine(); // Limpa o buffer
//        }
//    }
//
//    /**
//     * Cancela um censo (marca como "Cancelado").
//     * @param scanner O objeto Scanner para leitura de entrada.
//     * @param censoDAO O DAO de censos para realizar o cancelamento.
//     */
//    private static void cancelarCenso(Scanner scanner, CensoDAO censoDAO) {
//        System.out.print("Digite o código do censo a cancelar: ");
//        try {
//            int cod = scanner.nextInt();
//            scanner.nextLine(); // Consumir a nova linha
//            Censo censoParaCancelar = censoDAO.PesquisarByCod(cod);
//            if (censoParaCancelar == null) {
//                System.out.println("Censo com codigo " + cod + " nao encontrado para cancelamento.");
//                return;
//            }
//            if ("Cancelado".equals(censoParaCancelar.getStatusCenso())) {
//                System.out.println("Censo " + cod + " ja esta cancelado.");
//                return;
//            }
//
//            System.out.print("Tem certeza que deseja cancelar o censo " + cod + "? (s/n): ");
//            String confirm = scanner.nextLine().trim().toLowerCase();
//            if (confirm.equals("s")) {
//                boolean sucesso = censoDAO.cancelarCenso(cod);
//                if (sucesso) {
//                    System.out.println("Censo " + cod + " cancelado com sucesso!");
//                } else {
//                    System.out.println("Erro ao cancelar censo " + cod + ".");
//                }
//            } else {
//                System.out.println("Cancelamento do censo abortado.");
//            }
//        } catch (InputMismatchException e) {
//            System.out.println("Código invalido. Digite um numero inteiro.");
//            scanner.nextLine(); // Limpa o buffer
//        }
//    }
//
//    /**
//     * Lista todas as especies cadastradas.
//     * @param especiesDAO O DAO de especies para obter a lista.
//     */
//    private static void listarEspecies(EspeciesDAO especiesDAO) {
//        ArrayList<Especies> especies = especiesDAO.getEspeciesCadastradas();
//        if (especies.isEmpty()) {
//            System.out.println("Nenhuma especie cadastrada.");
//        } else {
//            System.out.println("\n--- Especies Cadastradas ---");
//            for (Especies e : especies) {
//                System.out.println(e);
//            }
//        }
//    }
//
//    /**
//     * Cadastra uma nova especie.
//     * @param scanner O objeto Scanner para leitura de entrada.
//     * @param especiesDAO O DAO de especies para inserir a nova especie.
//     */
//    private static void cadastrarEspecie(Scanner scanner, EspeciesDAO especiesDAO) {
//        System.out.println("\n--- Cadastrar Nova Especie ---");
//        System.out.print("Nome Cientifico: ");
//        String nomeCientifico = scanner.nextLine();
//        System.out.print("Nome Popular: ");
//        String nomePopular = scanner.nextLine();
//        System.out.print("Limite Norte (Latitude): ");
//        double limiteN = scanner.nextDouble();
//        System.out.print("Limite Sul (Latitude): ");
//        double limiteS = scanner.nextDouble();
//        scanner.nextLine(); // Consumir nova linha
//
//        Especies novaEspecie = new Especies(nomeCientifico, nomePopular, limiteN, limiteS);
//        especiesDAO.inserir(novaEspecie);
//        System.out.println("Especie '" + nomePopular + "' cadastrada com sucesso!");
//    }
//
//    /**
//     * Cadastra um novo usuario e observador.
//     * @param scanner O objeto Scanner para leitura de entrada.
//     * @param usuarioDAO O DAO de usuarios para inserir o novo usuario.
//     * @param observadorDAO O DAO de observadores para inserir o novo observador.
//     */
//    private static void cadastrarNovoUsuario(Scanner scanner, UsuarioDAO usuarioDAO, ObservadorDAO observadorDAO) {
//        System.out.println("\n--- Cadastro de Novo Usuario ---");
//        System.out.print("Informe seu nome: ");
//        String nome = scanner.nextLine();
//        String email;
//        boolean emailExistente;
//        do {
//            System.out.print("Informe seu email (sera seu login): ");
//            email = scanner.nextLine();
//            emailExistente = (usuarioDAO.buscar(email) != null);
//            if (emailExistente) {
//                System.out.println("Erro: Email ja cadastrado. Por favor, use outro email.");
//            }
//        } while (emailExistente);
//
//        String senha1;
//        String senha2;
//        boolean senhasIguais;
//        do {
//            System.out.print("Informe sua senha: ");
//            senha1 = scanner.nextLine();
//            System.out.print("Confirme sua senha: ");
//            senha2 = scanner.nextLine();
//            senhasIguais = senha1.equals(senha2);
//            if (!senhasIguais) {
//                System.out.println("Senhas diferentes. Tente novamente.");
//            }
//        } while (!senhasIguais);
//
//        Usuario novoUsuario = new Usuario(email, senha2);
//        usuarioDAO.inserir(novoUsuario);
//
//        Observador novoObservador = new Observador(nome, novoUsuario);
//        observadorDAO.inserir(novoObservador);
//
//        System.out.println("Cadastro de usuario e observador realizado com sucesso!");
//    }
//
//    /**
//     * Lista todos os observadores cadastrados.
//     * @param observadorDAO O DAO de observadores para obter a lista.
//     */
//    private static void listarObservadores(ObservadorDAO observadorDAO) {
//        ArrayList<Observador> observadores = observadorDAO.listar();
//        if (observadores.isEmpty()) {
//            System.out.println("Nenhum observador cadastrado.");
//        } else {
//            System.out.println("\n--- Observadores Cadastrados ---");
//            for (Observador obs : observadores) {
//                System.out.println(obs);
//            }
//        }
//    }
//}