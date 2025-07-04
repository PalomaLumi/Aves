// view/Principal.java
package view;
import control.CensoControler;
import control.UsuarioControler;
import model.Usuario;
/**
 * Classe responsável por inciar  
 * @author lumi
 */
public class Principal {
    public static void main(String[] args) {
        System.out.println("--- Sistema de Registro de Censo de Aves Marinhas ---");
        
        // 1. Inicia o processo de login
        UsuarioControler usuarioController = new UsuarioControler();
        Usuario usuarioAutenticado = usuarioController.iniciar(); 
        
        // 2. Se o login foi um sucesso, inicia o sistema principal
        if (usuarioAutenticado != null) {
            CensoControler censoController = new CensoControler(usuarioAutenticado);
            censoController.iniciar();
        }
        
        System.out.println("Programa finalizado.");
    }
}

