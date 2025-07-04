/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package control;
import model.Usuario;
import model.UsuarioDAO;
import view.UsuarioView;
import model.TipoUsuario; 
import model.ExObservador; 
import model.ObservadorDAO;
/**
 * Controler responsavel por gerenciar a autenticacao e
 * cadastro de usuarios/observadores. Atua como intermediário entre UsuarioView (que interage com o usuário)
 * e o UsuarioDAO (que gerencia os dados).
 * @author lumi
 */
public class UsuarioControler {
    private final UsuarioDAO usuarioDAO;
    private final UsuarioView usuarioView;
    private final ObservadorDAO observadorDAO;

    public UsuarioControler() {
        this.usuarioDAO = UsuarioDAO.getInstance();
        this.usuarioView = new UsuarioView();
        this.observadorDAO = ObservadorDAO.getInstance();
    }
    /**
     * Inicia o fluxo de autenticacao, exibindo o menu de 1 login/2 cadastro.
     * Este método fica em loop até que um usuario faca login com sucesso
     * ou decida sair do programa.
     * @return O objeto Usuario que foi autenticado, ou null se o usuario optou por sair ou algo no cadastro estiver incorreto.
     */
    public Usuario iniciar()   {
        while (true) {
            int opcao = usuarioView.exibirMenuAutenticacao();
            
            switch (opcao) {
                case 1 -> {// Fazer Login                    
                    Usuario usuarioLogado = processarLogin();
                    // Se o login for bem-sucedido, o usuario é retornado e o loop encerra.
                    if (usuarioLogado != null) {
                        return usuarioLogado;
                    }
                }
                case 2 ->// Cadastrar Novo Usuario
                    processarCadastro();
                    
                // Após o cadastro, o break faz o loop continuar para o menu de login.

                case 0 -> {
                    // Sair do Programa
                    usuarioView.exibirMensagem("Saindo...");
                    return null; // Retorna null para sinalizar à classe Principal que deve encerrar.
                }
                default -> usuarioView.exibirMensagem("Opcao invalida. Tente novamente.");
            }
        }
    }
    
    //#1
    public Usuario processarLogin() {
        // 1. Pede os dados para a View 
        String[] credenciais = usuarioView.solicitarCredenciais();
        String login = credenciais[0];
        String senha= credenciais[1];

        // 2. Tenta autenticar usando o DAO
        Usuario usuarioAutenticado = usuarioDAO.autenticar(login, senha);

        // 3. Verifica o resultado e informa o usuario através da View
        if (usuarioAutenticado != null) {
            // se autentica :
            usuarioView.exibirMensagem("\nLogin concluido com sucesso !");
            return usuarioAutenticado; // Retorna o objeto do usuario
        } else {
            //Se não autntica: erro  e apaga
            usuarioView.exibirMensagem("\nUsuario ou senha invalidos.");
            return null; // Retorna nulo para indicar que o login falhou
        }
     }
    //#2 Método privado que encapsula e gerencia todo o processo de cadastro de um novo usuario.
    private void processarCadastro() {
        // 1. Pede os dados para a View
        String[] dados = usuarioView.solicitarDadosCadastro();
        String tipoOpcao = dados[0];        
        String nome = dados[1];
	String instituicao = dados[2];
    	String experienciaOpcao = dados[3];    	
        String login = dados[4];
        String senha = dados[5];
        String confirmarSenha=dados[6];
       
        // 2. Controle processa e valida os dados
        if (login.isEmpty() || senha.isEmpty() || nome.isEmpty()) {
            usuarioView.exibirMensagem("Login, senha e nome sao OBRIGATORIOS!!");
            return;
        }
        
        //3. Confirma se as senhas são iguais
        if (!senha.equals(confirmarSenha)) {
        // Se não forem iguais, exibe uma mensagem de erro e para o processo.
        usuarioView.exibirMensagem("ERRO: As senhas nao sao iguais, tente novamente!");
        return; 
        }
         //4. Define experiencia do Observador
         ExObservador experienciaEnum;
        switch (experienciaOpcao) {
        case "1":
            experienciaEnum = ExObservador.AveEmb;
            break;
        case "3":
            experienciaEnum = ExObservador.Emb;
            break;
        case "4":
            experienciaEnum = ExObservador.Ave;
            break;
        case "2":
        default: // Se digitar qualquer outra coisa, assume "Sem Experiência"
            experienciaEnum = ExObservador.SemEX;
            break;
    }
        
        //5. Define o tipo do usuario
        TipoUsuario tipo;
        if (tipoOpcao.equals("1")) {
            tipo = TipoUsuario.ADMIN;
        } else {
            tipo = TipoUsuario.COMUM;
        }

        // 6. Chama método do DAO com todos os dados
        boolean sucesso = observadorDAO.cadastrarObservador(login, senha, tipo, nome, instituicao, experienciaEnum);
        boolean sucesso1 = usuarioDAO.cadastrar(login, senha,tipo);

        // 7. Informa o resultado para a View
        if (sucesso&&sucesso1) {
            usuarioView.exibirMensagem("Usuario '" + login + "' cadastrado com sucesso!");
        } else {
            usuarioView.exibirMensagem("Falha no cadastro. O login '" + login + "' ja esta em uso.");
        }
    }
}