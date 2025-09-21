/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tipo.controladores;

import interfaces.IControladorATipo;
import interfaces.IGestorTipos;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import javax.swing.JOptionPane;
import tipos.modelos.GestorTipos;
import tipos.vistas.VentanaATipo;
import tipos.vistas.VentanaTipo;

/**
 *
 * @author matia
 */
public class ControladorATipo implements IControladorATipo{
    private VentanaATipo ventana;
    IGestorTipos gestorTipos = GestorTipos.crear();
    
    public ControladorATipo(VentanaTipo ventanaPadre) {
        ventana= new VentanaATipo(ventanaPadre, this);
        //Configuracion de la ventana.
        ventana.setLocationRelativeTo(null);
        ventana.setTitle(TITULO);
        ventana.setResizable(false);
        ventana.setVisible(true);
    } 
    

    @Override
    public void btnGuardarClic(ActionEvent evt) {
       String nuevoTipo = this.ventana.verCampoTexto();
       if(!this.gestorTipos.nuevoTipo(nuevoTipo).equals(IGestorTipos.EXITO)){
           JOptionPane.showMessageDialog(null, this.gestorTipos.nuevoTipo(nuevoTipo), "Error", JOptionPane.ERROR_MESSAGE);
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
                case KeyEvent.VK_ENTER:
                    this.btnGuardarClic(null);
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
}
