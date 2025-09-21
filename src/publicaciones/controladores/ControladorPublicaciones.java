/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package publicaciones.controladores;

import autores.modelos.Autor;
import autores.modelos.GestorAutores;
import grupos.controladores.ControladorAModificarGrupo;
import grupos.modelos.ModeloTablaGrupos;
import interfaces.IControladorAMGrupo;
import interfaces.IControladorAMPublicacion;
import interfaces.IControladorPublicaciones;
import interfaces.IGestorAutores;
import interfaces.IGestorPublicaciones;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.awt.event.WindowEvent;
import java.util.List;
import javax.swing.JOptionPane;
import principal.vistas.VistaPrincipal;
import publicaciones.modelos.GestorPublicaciones;
import publicaciones.modelos.ModeloTablaPublicaciones;
import publicaciones.modelos.Publicacion;
import publicaciones.vista.VentanaPublicaciones;

/**
 *
 * @author matia
 */
public class ControladorPublicaciones implements IControladorPublicaciones {
    private VentanaPublicaciones ventana;
    private IGestorPublicaciones gestorDePublicaciones= GestorPublicaciones.crear();
    private IGestorAutores gestorDeAutores= GestorAutores.crear();

    public ControladorPublicaciones(VistaPrincipal ventanaPadre) {
        ventana= new VentanaPublicaciones(ventanaPadre,this);
        
        //Boton borrar/modificar bloqueado
        if(gestorDePublicaciones.verPublicaciones().isEmpty()){
            ventana.verBtnBorrar().setEnabled(false);
            ventana.verBtnModificar().setEnabled(false);
        }else{
            ventana.verBtnBorrar().setEnabled(true);
            ventana.verBtnModificar().setEnabled(true);        
        }
        
        //Configuracion de la ventana.
        ventana.verTabla().setModel(new ModeloTablaPublicaciones());
        ventana.setTitle(TITULO);
        ventana.setLocationRelativeTo(null);
        ventana.setResizable(false);
        ventana.setVisible(true);
    } 

    @Override
    public void btnNuevaClic(ActionEvent evt) {
        List<Autor> listaDeAutores = gestorDeAutores.verAutores();
        if(!listaDeAutores.isEmpty()){
            IControladorAMPublicacion controladorDeAMPublicacion= new ControladorAMPublicacion(ventana,listaDeAutores.get(0));
        }
    }

    @Override
    public void btnModificarClic(ActionEvent evt) {
        int filaSeleccionada= this.ventana.verTabla().getSelectedRow();
        ModeloTablaPublicaciones modelo = (ModeloTablaPublicaciones)this.ventana.verTabla().getModel();        
        if(filaSeleccionada!=-1){
            List<Autor> listaDeAutores = gestorDeAutores.verAutores();
            
            Publicacion publicacion = modelo.verPublicacion(filaSeleccionada);
            if(!listaDeAutores.isEmpty()){
                IControladorAMPublicacion controladorVentanaModificarP = new ControladorAModificarPublicacion(ventana,listaDeAutores.get(0),publicacion);
            }
            
        }
    }

    @Override
    public void btnBorrarClic(ActionEvent evt) {
        int filaSeleccionada= this.ventana.verTabla().getSelectedRow();
        ModeloTablaPublicaciones modelo = (ModeloTablaPublicaciones)this.ventana.verTabla().getModel();        
        if(filaSeleccionada!=-1){
            Publicacion unaPublicacion= modelo.verPublicacion(filaSeleccionada);    
            int opcion = JOptionPane.showOptionDialog(null, CONFIRMACION, "Confirmación", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE, null,new Object[] {"Sí", "No"}, "No");
            if(opcion != 1){
                this.gestorDePublicaciones.borrarPublicacion(unaPublicacion);
            }   
        }
        
    }

    @Override
    public void btnVolverClic(ActionEvent evt) {
        this.ventana.dispose();
    }

    @Override
    public void btnBuscarClic(ActionEvent evt) {
        String titulo = ventana.verCampoTextoTitulo();
        
        if(titulo.isEmpty())
            this.ventana.verTabla().setModel(new ModeloTablaPublicaciones());
        else 
            this.ventana.verTabla().setModel(new ModeloTablaPublicaciones(titulo));
    }

    @Override
    public void ventanaObtenerFoco(WindowEvent evt) {
        if(gestorDePublicaciones.verPublicaciones().isEmpty()){
            ventana.verBtnBorrar().setEnabled(false);
            ventana.verBtnModificar().setEnabled(false);
        }else{
            ventana.verBtnBorrar().setEnabled(true);
            ventana.verBtnModificar().setEnabled(true);        
        }
        
        this.ventana.verTabla().setModel(new ModeloTablaPublicaciones());
    }

    @Override
    public void txtTituloPresionarTecla(KeyEvent evt) {
        char c = evt.getKeyChar();
        if (!Character.isLetter(c) && !Character.isDigit(c)) {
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
