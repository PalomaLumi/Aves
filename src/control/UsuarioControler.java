/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package control;

import model.Usuario;
import model.UsuarioDAO;
import view.UsuarioView;
import model.TipoUsuario; 
/**
 * Controller responsavel por gerenciar todo o fluxo de autenticacao e
 * cadastro de usuarios. Ele atua como o "portao de entrada" para o sistema.
 * 
 * @author lumi
 */
public class UsuarioControler {
    private final UsuarioDAO usuarioDAO;
    private final UsuarioView usuarioView;

    public UsuarioControler() {
        this.usuarioDAO = new UsuarioDAO();
        this.usuarioView = new UsuarioView();
    }

    /**
     * Inicia o fluxo de autenticacao, exibindo o menu de login/cadastro.
     * Este método fica em loop até que um usuario faca login com sucesso
     * ou decida sair do programa.
     * @return O objeto Usuario que foi autenticado, ou null se o usuario optou por sair.
     */
    public Usuario iniciar() {
        while (true) {
            int opcao = usuarioView.exibirMenuAutenticacao();
            
            switch (opcao) {
                case 1: // Fazer Login
                    Usuario usuarioLogado = processarLogin();
                    // Se o login for bem-sucedido, o usuario é retornado e o loop encerra.
                    if (usuarioLogado != null) {
                        return usuarioLogado;
                    }
                    break; // Se o login falhar, o break faz o loop continuar.

                case 2: // Cadastrar Novo Usuario
                    processarCadastro();
                    // Após o cadastro, o break faz o loop continuar para o menu de login.
                    break;

                case 0: // Sair do Programa
                    usuarioView.exibirMensagem("Saindo...");
                    return null; // Retorna null para sinalizar à classe Principal que deve encerrar.

                default:
                    usuarioView.exibirMensagem("Opcao invalida. Tente novamente.");
            }
        }
    }
    
     public Usuario processarLogin() {
        // 1. Pede os dados para a View 
        String[] credenciais = usuarioView.solicitarCredenciais();
        String login = credenciais[0];
        String senha= credenciais[1];

        // 2. Tenta autenticar usando o DAO
        Usuario usuarioAutenticado = usuarioDAO.autenticar(login, senha);

        // 3. Verifica o resultado e informa o usuario através da View
        if (usuarioAutenticado != null) {
            // Sucesso!
            usuarioView.exibirMensagem("\nLogin bem-sucedido!");
            return usuarioAutenticado; // Retorna o objeto do usuario
        } else {
            // Falha!
            usuarioView.exibirMensagem("\nUsuario ou senha invalidos.");
            return null; // Retorna nulo para indicar que o login falhou
        }
     }
//Método privado que encapsula e gerencia todo o processo de cadastro de um novo usuario.
 //*/
    private void processarCadastro() {
        // 1. Pede os dados para a View
        String[] dados = usuarioView.solicitarDadosCadastro();
        String login = dados[0];
        String senha = dados[1];
        String nome = dados[2];
	String instituicao = dados[3];
    	String experiencia = dados[4];
    	String tipoOpcao = dados[5];
        

        // 2. Controller processa e valida os dados
        if (login.isEmpty() || senha.isEmpty() || nome.isEmpty()) {
            usuarioView.exibirMensagem("Login, senha e nome sao OBRIGATORIOS!!");
            return;
        }

        TipoUsuario tipo;
        if (tipoOpcao.equals("1")) {
            tipo = TipoUsuario.ADMIN;
        } else {
            tipo = TipoUsuario.COMUM;
        }

        // 3. Controller chama o novo método do DAO com todos os dados
        boolean sucesso = usuarioDAO.cadastrar(login, senha, tipo, nome, instituicao, experiencia);

        // 4. Controller informa o resultado para a View
        if (sucesso) {
            usuarioView.exibirMensagem("Usuário '" + login + "' cadastrado com sucesso!");
        } else {
            usuarioView.exibirMensagem("Falha no cadastro. O login '" + login + "' já está em uso.");
        }
    }
}