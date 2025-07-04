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
            scanner.nextLine(); 
            return opcao;
        } catch (InputMismatchException e) {
            scanner.nextLine(); 
            return -1; // Retorna um valor que indica opção inválida
        }
    }

    /**
     * Solicita as credenciais de login (usuário e senha).
     * @return um array de String contendo [login,senha].
     */
    public String[] solicitarCredenciais() {
        System.out.println("\n->> TELA DE LOGIN <<-");
        System.out.print("Usuario: ");
        String login = scanner.nextLine();
        System.out.print("Senha: ");
        String senha = scanner.nextLine();
        return new String[]{login, senha};// AQUI TENTEI IMPLEMENTAR O HASH,
    }
    
    /**
     * Solicita os dados para o cadastro de um novo usuário.
     * @return um array de String contendo [ tipo, nome, instituicao, experiencia,login, senha,confirmarSenha].
     */
    public String[] solicitarDadosCadastro() {
        System.out.println("\n--- CADASTRO DE NOVO USUARIO E OBSERVADOR ---");
        
        //#1.Pergunta o tipo de usuário
        System.out.println("\nQual o tipo deste usuario:");
        System.out.println("1. Administrador");
        System.out.println("2. Observador Comum");
        System.out.print("Opcao: ");
        String tipo = scanner.nextLine();
        
        //#2. Coleta dados do Observador
        System.out.print("Digite o nome completo do observador: ");
        String nome = scanner.nextLine();
        System.out.print("\nDigite a instituicao (ex: IFRS, FURG, UFRGS, ICMBio: ");
        String instituicao = scanner.nextLine();
        System.out.println("Selecione o nivel de experiencia do observador:");
        System.out.println("    1. Experiencia com Aves e Embarques");
        System.out.println("    2. Sem Experiencia");
        System.out.println("    3. Experiencia com Embarques (mas nao com aves)");
        System.out.println("    4. Experiencia com Aves (mas nao embarcado)");
        System.out.print("Opcao de experiencia: ");
        String experienciaOpcao = scanner.nextLine();
       
        //#3. Coleta dados do Usuário
        System.out.print("Digite o email de acesso (login): ");
        String login = scanner.nextLine();
        System.out.print("Digite a senha: ");
        String senha = scanner.nextLine();

        //#4.Confirme a senha 
        System.out.print("Confirme a senha: ");
        String confirmarSenha = scanner.nextLine();
        
        //#4.retorna com os dados

        return new String[]{tipo, nome, instituicao, experienciaOpcao,login, senha,confirmarSenha};
    }

    /**
     * Exibe uma mensagem  para o usuário.
     * @param mensagem A mensagem a ser exibida.
     */
    public void exibirMensagem(String mensagem) {
        System.out.println(mensagem);
    }
}