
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


public class ControladorAModificarGrupo implements IControladorAMGrupo{
    
    private VentanaAMGrupos ventana;
    private IGestorGrupos gestorDeGrupos = GestorGrupos.crear();
    private String nombreGrupo;
    
    public ControladorAModificarGrupo(VentanaGrupos ventanaPadre, String nombreGrupo) {
        ventana= new VentanaAMGrupos(ventanaPadre,this);
        this.nombreGrupo = nombreGrupo;

        ventana.verBtnModificar().setEnabled(true); 
        ventana.verTablaMiembros().setModel(new ModeloTablaAutores(nombreGrupo));
        ventana.setTitle(TITULO_MODIFICAR);
        ventana.getCampoTxtNombre().setEnabled(false);
        ventana.getCampoTxtNombre().setText(this.gestorDeGrupos.verGrupo(nombreGrupo).verNombre());
        ventana.getCampoTxtDescripcion().setText(this.gestorDeGrupos.verGrupo(nombreGrupo).verDescripcion());

        ventana.setLocationRelativeTo(null);
        ventana.setResizable(false);
        ventana.setVisible(true);
    }

    @Override
    public void btnGuardarClic(ActionEvent evt) {
       String descripcionGrupo = this.ventana.verCampoTextoDescripcion();
       if(!this.gestorDeGrupos.modificarGrupo(gestorDeGrupos.verGrupo(nombreGrupo), descripcionGrupo).equals(IGestorGrupos.EXITO)){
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
        this.ventana.getCampoTxtNombre().setEnabled(false);
        this.ventana.getCampoTxtNombre().setText(this.gestorDeGrupos.verGrupo(nombreGrupo).verNombre());
        this.ventana.getCampoTxtDescripcion().setText(this.gestorDeGrupos.verGrupo(nombreGrupo).verDescripcion());
        this.ventana.verTablaMiembros().setModel(new ModeloTablaAutores(nombreGrupo));
    }

    @Override
    public void btnModificarMiembrosClic(ActionEvent evt) {
        IControladorModificarMiembros VentanaModificarMiembros = new ControladorAModificarMiembros(ventana,nombreGrupo);
    }   
    
    
    
}
