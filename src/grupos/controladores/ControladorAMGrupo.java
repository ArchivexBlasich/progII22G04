
package grupos.controladores;

import grupos.modelos.GestorGrupos;
import grupos.modelos.ModeloTablaAutores;
import grupos.vistas.VentanaAMGrupos;
import grupos.vistas.VentanaGrupos;
import interfaces.IControladorAMGrupo;
import static interfaces.IControladorGrupos.TITULO;
import interfaces.IControladorModificarMiembros;
import interfaces.IGestorGrupos;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.awt.event.WindowEvent;
import javax.swing.JOptionPane;


public class ControladorAMGrupo implements IControladorAMGrupo{
    
    private VentanaAMGrupos ventana;
    private IGestorGrupos gestorDeGrupos = GestorGrupos.crear();
    private ModeloTablaAutores tablaAutores = new ModeloTablaAutores(null);

    public ControladorAMGrupo(VentanaGrupos ventanaPadre) {
        ventana= new VentanaAMGrupos(ventanaPadre,this);


        ventana.verBtnModificar().setEnabled(false);
        if(tablaAutores.verListaAutores() != null)
            tablaAutores.verListaAutores().clear();
        ventana.verTablaMiembros().setModel(new ModeloTablaAutores(null));
        ventana.setTitle(TITULO_NUEVO);

        ventana.setLocationRelativeTo(null);
        ventana.setResizable(false);
        ventana.setVisible(true);
    }

    @Override
    public void btnGuardarClic(ActionEvent evt) {
       String nombreGrupo = this.ventana.verCampoTextoNombre();
       String descripcionGrupo = this.ventana.verCampoTextoDescripcion();
       if(!this.gestorDeGrupos.nuevoGrupo(nombreGrupo, descripcionGrupo).equals(IGestorGrupos.EXITO)){
           JOptionPane.showMessageDialog(null, this.gestorDeGrupos.nuevoGrupo(nombreGrupo, descripcionGrupo), "Error", JOptionPane.ERROR_MESSAGE);
       }
       this.ventana.dispose();
       
    }

    @Override
    public void btnCancelarClic(ActionEvent evt) {
        this.ventana.dispose();
    }


    @Override
    public void txtNombrePresionarTecla(KeyEvent evt) {
        char c = evt.getKeyChar();
        if (!Character.isLetter(c)) {
            switch(c) {
                case KeyEvent. VK_ENTER: 
                    break;
                case KeyEvent.VK_BACK_SPACE:
                case KeyEvent.VK_DELETE:
                case KeyEvent.VK_SPACE:
                    break;
                default:
                    evt.consume() ;
                    break;
            }
        }
    }

    @Override
    public void txtDescripcionPresionarTecla(KeyEvent evt) {
        char c = evt.getKeyChar();
        if (!Character.isLetter(c)) {
            switch(c) {
                case KeyEvent. VK_ENTER:
                    break;
                case KeyEvent.VK_BACK_SPACE:
                case KeyEvent.VK_DELETE:
                case KeyEvent.VK_SPACE:
                    break;
                default:
                    evt.consume() ;
                    break;
            }
        }
    }

    @Override
    public void ventanaObtenerFoco(WindowEvent evt) {
    }

    @Override
    public void btnModificarMiembrosClic(ActionEvent evt) {
        
    }   
    
    
    
}
