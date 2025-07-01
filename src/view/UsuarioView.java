/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Classe responsável por toda a interface com o usuário relacionada à autenticação.
 * Exibe o menu de login/cadastro, solicita credenciais e mostra mensagens.
 * @author lumi
 */
public class UsuarioView {
    private final Scanner scanner;

    public UsuarioView() {
        // Nota: Em uma aplicação maior, seria ideal ter um único Scanner
        // criado na classe Principal e passado para as Views para evitar
        // problemas ao fechar o System.in. Para este projeto, esta abordagem funciona.
        this.scanner = new Scanner(System.in);
    }
    
    /**
     * Exibe o menu inicial de autenticação e captura a escolha do usuário.
     * @return O número da opção escolhida (1, 2, 0) ou -1 para entrada inválida.
     */
    public int exibirMenuAutenticacao() {
        System.out.println("\n->> BEM-VINDO AO SISTEMA <<-");
        System.out.println("1. Fazer Login");
        System.out.println("2. Cadastrar Novo Usuario");
        System.out.println("0. Sair do Programa");
        System.out.print("Escolha uma opcao: ");
        try {
            int opcao = scanner.nextInt();
            scanner.nextLine(); // Limpa o buffer do teclado
            return opcao;
        } catch (InputMismatchException e) {
            scanner.nextLine(); // Limpa o buffer em caso de erro
            return -1; // Retorna um valor que indica opção inválida
        }
    }

    /**
     * Solicita as credenciais de login (usuário e senha).
     * @return um array de String contendo [username, password].
     */
    public String[] solicitarCredenciais() {
        System.out.println("\n->> TELA DE LOGIN <<-");
        System.out.print("Usuario: ");
        String username = scanner.nextLine();
        System.out.print("Senha: ");
        String password = scanner.nextLine();
        return new String[]{username, password};
    }
    
    /**
     * Solicita os dados para o cadastro de um novo usuário.
     * @return um array de String contendo [username, password, confirmPassword].
     */
    public String[] solicitarDadosCadastro() {
    System.out.println("\n--- CADASTRO DE NOVO USUÁRIO E OBSERVADOR ---");
    
    // Coleta dados do Usuário
    System.out.print("Digite o email de acesso (login): ");
    String login = scanner.nextLine();
    System.out.print("Digite a senha: ");
    String senha = scanner.nextLine();
    
    // Coleta dados do Observador
    System.out.print("Digite o nome completo do observador: ");
    String nome = scanner.nextLine();
    System.out.print("Digite a instituica (ex: UFRGS, ICMBio): ");
    String instituicao = scanner.nextLine();
    System.out.print("Digite o nivel de experiencia (ex: Iniciante, Avancado): ");
    String experiencia = scanner.nextLine();
    
    // Pergunta o tipo de usuário
    System.out.println("Qual o tipo deste usuario:");
    System.out.println("1. Administrador");
    System.out.println("2. Observador Comum");
    System.out.print("Opção: ");
    String tipo = scanner.nextLine();
    
    return new String[]{login, senha, nome, instituicao, experiencia, tipo};
}

    /**
     * Exibe uma mensagem genérica para o usuário.
     * @param mensagem A mensagem a ser exibida.
     */
    public void exibirMensagem(String mensagem) {
        System.out.println(mensagem);
    }
}