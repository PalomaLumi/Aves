/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package control;
import java.util.ArrayList;
import model.Censo;
import model.CensoDAO;
import model.Especies;
import model.EspeciesDAO;
import model.Usuario;
import view.CensoView;
import model.TipoUsuario; 

/**
 * Controler responsável pelo gerenciamento de Censos.
 *Atua como intermediário entre a CensoView (que interage com o usuário)
 * e o CensoDAO (que gerencia os dados).
 * @author lumi
 */
    public class CensoControler {
        private final CensoView view;
        private final CensoDAO censoDAO;
        private final EspeciesDAO especiesDAO;
        private final Usuario usuarioLogado; // Guarda a informação de quem está logado

    /**
     * Construtor que inicializa o controlador
     * @param usuarioLogado O usuário que foi autenticado e irá realizar as atividades de observação
     */
    public CensoControler(Usuario usuarioLogado) {
        this.view = new CensoView();
        this.censoDAO = CensoDAO.getInstance();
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
                case 6:
                    listarEspecies();
                    break;
                case 0:
                    view.exibirMensagem("Encerrando sessao.");
                    view.fecharScanner(); // Fecha o scanner ao sair
                    return; // Encerra o método e o loop
                default:
                    view.exibirMensagem("Opcao invalida. Tente novamente.");
            }
        }
    }
    
    //#1.
    private void registrarNovoCenso() {
        view.exibirMensagem("\n--- Registrar Novo Censo ---");
        
    // Passa o usuário logado para o método de coleta, garantindo que o censo seja associado ao seu criador.        
    Censo novoCenso = view.coletarDadosCenso(this.usuarioLogado);

        if (novoCenso != null) {
            censoDAO.inserir(novoCenso);
            view.exibirMensagem("Censo registrado com sucesso! Codigo: " + novoCenso.getCodigo());
        } else {
            view.exibirMensagem("Registro de censo não finalizadoe/ou cancelado.");
        }
    }
    
    //#2.
    private void listarCensos() {
        ArrayList<Censo> listaDeCensos = censoDAO.listar();
        view.exibirListaDeCensos(listaDeCensos);
    }
    
    //#3.
    private void pesquisarCenso() {
        int codigo = view.solicitarCodigo("Digite o codigo do censo a pesquisar: ");
        if (codigo != -1) {
            Censo censo = censoDAO.pesquisarPorCodigo(codigo);
            view.exibirCenso(censo);
        } else {
            view.exibirMensagem("Entrada de codigo invalida.");
        }
    }
    
    //#4. Apenas para ADMIN
    private void editarCenso() {
       // 1. Verifica se o usuário logado NÃO é um ADMIN.
    if (this.usuarioLogado.getTipo() != TipoUsuario.ADMIN) {
        // 2. Se não for, exibe uma mensagem de acesso negado e encerra o método.
        view.exibirMensagem("ERRO: Acesso negado. Apenas administradores podem editar censos.");
        return; 
    }
        // 3. Se o usuário for um ADMIN
    int codigo = view.solicitarCodigo("Digite o codigo do censo a editar: ");
    if (codigo == -1) {
        view.exibirMensagem("Entrada de codigo invalida.");
        return;
    }
    if (censoDAO.pesquisarPorCodigo(codigo) == null) {
        view.exibirMensagem("Censo com codigo " + codigo + " nao encontrado.");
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
        view.exibirMensagem("Edicao cancelada.");
    }
}
     
    //#5. Apenas para ADMIN
   private void excluirCenso() {
    // 1. Verifica se o usuário logado NÃO é um ADMIN.
    if (this.usuarioLogado.getTipo() != TipoUsuario.ADMIN) {
        // 2. Se não for, exibe uma mensagem de acesso negado e encerra o método.
        view.exibirMensagem("ERRO: Acesso negado. Apenas administradores podem excluir censos.");
        return;
    }   
    // 3. Se o usuário for um ADMIN
    int codigo = view.solicitarCodigo("Digite o codigo do censo que deseja excluir: ");
    if (codigo == -1) {
        view.exibirMensagem("Entrada de codigo invalida.");
        return;
    }
    
    Censo censoParaExcluir = censoDAO.pesquisarPorCodigo(codigo);
    
    if (censoParaExcluir != null) {
        if (censoDAO.excluir(censoParaExcluir)) {
            view.exibirMensagem("Censo EXCLUIDO com sucesso!");
        } else {
            view.exibirMensagem("Falha ao excluir censo.");
        }
    } else {
        view.exibirMensagem("Censo nao encontrado.");
    }
}

    //#6. 
    private void listarEspecies() {
        // 1. O Controler pede a lista de OBJETOS para o DAO.   
        ArrayList<Especies> listaCompleta = especiesDAO.listar();
        // 2. O Controler entrega a lista de OBJETOS para a View, 
        view.exibirListaDeEspecies(listaCompleta);
    }
}
