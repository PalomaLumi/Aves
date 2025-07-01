/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package control;

/**
 *
 * @author lumi
 */

import java.util.ArrayList;
import model.Censo;
import model.CensoDAO;
import model.Especies;
import model.EspeciesDAO;
import model.Usuario;
import view.CensoView;
import model.TipoUsuario; 

/**
 * Controller responsável por orquestrar o fluxo de gerenciamento de Censos.
 * Ele atua como intermediário entre a CensoView (que interage com o usuário)
 * e o CensoDAO (que gerencia os dados).
 */
public class CensoControler {
    private final CensoView view;
    private final CensoDAO censoDAO;
    private final EspeciesDAO especiesDAO;
    private final Usuario usuarioLogado; // Guarda a informação de quem está logado

    /**
     * Construtor que inicializa o controller com suas dependências.
     * @param usuarioLogado O usuário que foi autenticado e está realizando as operações.
     */
    public CensoControler(Usuario usuarioLogado) {
        this.view = new CensoView();
        this.censoDAO = new CensoDAO();
        this.especiesDAO = new EspeciesDAO();
        this.usuarioLogado = usuarioLogado;
    }

    /**
     * Inicia o loop principal do menu de gerenciamento de censos.
     */
    public void iniciar() {
        view.exibirMensagem("Sessao iniciada para: " + usuarioLogado.getUsername());

        while (true) {
            int opcao = view.exibirMenuPrincipal();

            switch (opcao) {
                case 1:
                    registrarNovoCenso();
                    break;
                case 2:
                    listarCensos();
                    break;
                case 3:
                    pesquisarCenso();
                    break;
                case 4:
                    editarCenso();
                    break;
                case 5:
                    excluirCenso();
                    break;
//                case 6:
//                    cancelarCenso();
//                    break;
                case 7:
                    listarEspecies();
                    break;
                case 0:
                    view.exibirMensagem("Encerrando sessão.");
                    view.fecharScanner(); // Fecha o scanner ao sair
                    return; // Encerra o método e o loop
                default:
                    view.exibirMensagem("Opção inválida. Tente novamente.");
            }
        }
    }

    private void registrarNovoCenso() {
        view.exibirMensagem("\n--- Registrar Novo Censo ---");
        // Passa o usuário logado para o método de coleta,
        // garantindo que o censo seja associado ao seu criador.
        Censo novoCenso = view.coletarDadosCenso(this.usuarioLogado);

        if (novoCenso != null) {
            censoDAO.inserir(novoCenso);
            view.exibirMensagem("Censo registrado com sucesso! Codigo: " + novoCenso.getCodigo());
        } else {
            view.exibirMensagem("Registro de censo cancelado.");
        }
    }

    private void listarCensos() {
        ArrayList<Censo> listaDeCensos = censoDAO.listar();
        view.exibirListaDeCensos(listaDeCensos);
    }

    private void pesquisarCenso() {
        int codigo = view.solicitarCodigo("Digite o codigo do censo a pesquisar: ");
        if (codigo != -1) {
            Censo censo = censoDAO.pesquisarPorCodigo(codigo);
            view.exibirCenso(censo);
        } else {
            view.exibirMensagem("Entrada de codigo invalida.");
        }
    }

    private void editarCenso() {
    // --- BLOCO DE PERMISSÃO ADICIONADO ---
    // 1. Verifica se o usuário logado NÃO é um ADMIN.
    if (this.usuarioLogado.getTipo() != TipoUsuario.ADMIN) {
        // 2. Se não for, exibe uma mensagem de acesso negado e encerra o método.
        view.exibirMensagem("ERRO: Acesso negado. Apenas administradores podem editar censos.");
        return; 
    }
    // --- FIM DO BLOCO DE PERMISSÃO ---

    // 3. Se o usuário for um ADMIN, o resto do código executa normalmente.
    int codigo = view.solicitarCodigo("Digite o código do censo a editar: ");
    if (codigo == -1) {
        view.exibirMensagem("Entrada de código inválida.");
        return;
    }

    if (censoDAO.pesquisarPorCodigo(codigo) == null) {
        view.exibirMensagem("Censo com código " + codigo + " não encontrado.");
        return;
    }
    
    view.exibirMensagem("Insira os novos dados para o censo " + codigo + ":");
    Censo novosDados = view.coletarDadosCenso(this.usuarioLogado);
    
    if (novosDados != null) {
        if (censoDAO.editar(codigo, novosDados)) {
            view.exibirMensagem("Censo editado com sucesso!");
        } else {
            view.exibirMensagem("Falha ao editar censo.");
        }
    } else {
        view.exibirMensagem("Edição cancelada.");
    }
}

   private void excluirCenso() {
    // --- BLOCO DE PERMISSÃO ADICIONADO ---
    if (this.usuarioLogado.getTipo() != TipoUsuario.ADMIN) {
        view.exibirMensagem("ERRO: Acesso negado. Apenas administradores podem excluir censos.");
        return;
    }
    // --- FIM DO BLOCO DE PERMISSÃO ---

    // Se o usuário for um ADMIN, o resto do código executa normalmente.
    int codigo = view.solicitarCodigo("Digite o código do censo a excluir: ");
    if (codigo == -1) {
        view.exibirMensagem("Entrada de código inválida.");
        return;
    }
    
    Censo censoParaExcluir = censoDAO.pesquisarPorCodigo(codigo);
    
    if (censoParaExcluir != null) {
        if (censoDAO.excluir(censoParaExcluir)) {
            view.exibirMensagem("Censo excluído com sucesso!");
        } else {
            view.exibirMensagem("Falha ao excluir censo.");
        }
    } else {
        view.exibirMensagem("Censo não encontrado.");
    }
}

//    private void cancelarCenso() {
//        int codigo = view.solicitarCodigo("Digite o código do censo para marcar como CANCELADO: ");
//         if (codigo == -1) {
//            view.exibirMensagem("Entrada de código inválida.");
//            return;
//        }
//
//        if (censoDAO.cancelarCenso(codigo)) {
//            view.exibirMensagem("Censo " + codigo + " marcado como CANCELADO.");
//        } else {
//            view.exibirMensagem("Não foi possível cancelar o censo (código não encontrado).");
//        }
//    };
private void listarEspecies() {
    // 1. O Controller pede a lista de OBJETOS para o DAO.
    // A variável agora guarda uma lista de Especies, não de Strings.
    ArrayList<Especies> listaCompleta = especiesDAO.listar();
    
    // 2. O Controller entrega a lista de OBJETOS para a View, 
    // que agora tem um método que sabe como exibi-los.
    view.exibirListaDeEspecies(listaCompleta);
}
}
