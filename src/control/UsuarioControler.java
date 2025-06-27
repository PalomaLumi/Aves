/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package control;

import model.Usuario;
import model.UsuarioDAO;
import view.UsuarioView;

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
        String username = credenciais[0];
        String password = credenciais[1];

        // 2. Tenta autenticar usando o DAO
        Usuario usuarioAutenticado = usuarioDAO.autenticar(username, password);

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
        String username = dados[0];
        String password = dados[1];
        String confirmPassword = dados[2];

        // 2. Aplica as regras de negócio
        if (username.isEmpty() || password.isEmpty()) {
            usuarioView.exibirMensagem("Nome de usuario e senha nao podem ser vazios.");
            return; // Encerra o método aqui
        }

        if (!password.equals(confirmPassword)) {
            usuarioView.exibirMensagem("As senhas nao coincidem. Tente novamente.");
            return; // Encerra o método aqui
        }

        // 3. Chama o DAO para tentar salvar
        boolean sucesso = usuarioDAO.cadastrar(username, password);

        // 4. Pede para a View mostrar o resultado
        if (sucesso) {
            usuarioView.exibirMensagem("Usuario '" + username + "' cadastrado com sucesso! Agora voce pode fazer login.");
        } else {
            usuarioView.exibirMensagem("Falha no cadastro. O nome de usuario '" + username + "' ja existe.");
        }
    }
}