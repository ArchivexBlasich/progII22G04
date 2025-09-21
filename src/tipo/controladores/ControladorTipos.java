/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tipo.controladores;

import interfaces.IControladorATipo;
import interfaces.IControladorTipos;
import interfaces.IGestorTipos;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.awt.event.WindowEvent;
import javax.swing.JOptionPane;
import principal.vistas.VistaPrincipal;
import tipos.modelos.GestorTipos;
import tipos.modelos.ModeloTablaTipo;
import tipos.modelos.Tipo;
import tipos.vistas.VentanaTipo;

/**
 *
 * @author matia
 */
public class ControladorTipos implements IControladorTipos{
    private VentanaTipo ventana;
    private IGestorTipos gestorTipos = GestorTipos.crear();
    
   
    
    public ControladorTipos(VistaPrincipal ventanaPadre) {

        ventana= new VentanaTipo(ventanaPadre,this);
        //Configuracion de la ventana.
        ventana.verTabla().setModel(new ModeloTablaTipo());
        ventana.setTitle(TITULO);
        ventana.setLocationRelativeTo(null);
        ventana.setResizable(false);
        ventana.setVisible(true);
    } 
    
    
    
   

    @Override
    public void btnNuevoClic(ActionEvent evt) {
        IControladorATipo ventanaCrearTipo = new ControladorATipo(ventana);
        
    }

    @Override
    public void btnBorrarClic(ActionEvent evt) {
        int filaSeleccionada= this.ventana.verTabla().getSelectedRow();
        ModeloTablaTipo modelo = (ModeloTablaTipo)this.ventana.verTabla().getModel();        
        if(filaSeleccionada!=-1){
            Tipo tipo= modelo.verTipo(filaSeleccionada);    
            int opcion = JOptionPane.showOptionDialog(null, IControladorTipos.CONFIRMACION,"Ventana Borrar", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE, null,new Object[] {"Sí", "No"}, "No");
            if(opcion != 1){
                gestorTipos.borrarTipo(tipo);
            }
                
        }
    }

    @Override
    public void btnVolverClic(ActionEvent evt) {
        this.ventana.dispose();
    }

    @Override
    public void btnBuscarClic(ActionEvent evt) {   
        String cadena = ventana.verCampoTexto();
        
        if(cadena.isEmpty())
            this.ventana.verTabla().setModel(new ModeloTablaTipo());
        else 
            this.ventana.verTabla().setModel(new ModeloTablaTipo(cadena));
        
    }

    @Override
    public void ventanaObtenerFoco(WindowEvent evt) {  //Cada vez que se cierra la ventana nuevo y borrar se actualiza la tabla.
        this.ventana.verTabla().setModel(new ModeloTablaTipo());
    }

    @Override
    public void txtNombrePresionarTecla(KeyEvent evt) {
        char c = evt.getKeyChar();
        if (!Character.isLetter(c)){
            switch(c) {
                case KeyEvent. VK_ENTER:
                    this.btnBuscarClic(null); 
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