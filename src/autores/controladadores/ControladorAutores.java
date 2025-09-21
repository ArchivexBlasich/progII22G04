package autores.controladadores;

import autores.modelos.ModeloTablaProfesor;
import autores.modelos.ModeloTablaAlumnos;
import autores.modelos.Alumno;
import autores.modelos.GestorAutores;
import autores.modelos.Profesor;
import autores.vistas.VentanaAutores;
import interfaces.IControladorAMAlumno;
import interfaces.IControladorAMProfesor;
import interfaces.IControladorAutores;
import interfaces.IControladorTipos;
import interfaces.IGestorAutores;

import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.awt.event.WindowEvent;
import javax.swing.JOptionPane;
import principal.vistas.VistaPrincipal;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author matia
 */
public class ControladorAutores implements IControladorAutores {
    private VentanaAutores ventana;
    private IGestorAutores gestorDeAutores= GestorAutores.crear();

    public ControladorAutores(VistaPrincipal ventanaPadre) {
        ventana= new VentanaAutores(ventanaPadre,this);
        
        //Boton borrar/modificar bloqueado
        if(gestorDeAutores.verProfesores().isEmpty()){
            ventana.verButtonBorrarProfesor().setEnabled(false);
            ventana.verButtonModificarProfesor().setEnabled(false);
        }else{
            ventana.verButtonBorrarProfesor().setEnabled(true);
            ventana.verButtonModificarProfesor().setEnabled(true);     
        }
        
        if(gestorDeAutores.verAlumnos().isEmpty()){
            ventana.verButtonBorrarAlumno().setEnabled(false);
            ventana.verButtonModificarAlumno().setEnabled(false);            
        }else{
            ventana.verButtonBorrarAlumno().setEnabled(true);
            ventana.verButtonModificarAlumno().setEnabled(true);            
        }
            
        
        if(gestorDeAutores.verAlumnos().isEmpty()){
            ventana.verButtonBorrarAlumno().setEnabled(false);
            ventana.verButtonModificarAlumno().setEnabled(false);
        }else{
            ventana.verButtonBorrarAlumno().setEnabled(true);
             ventana.verButtonModificarAlumno().setEnabled(true);
        }

        
        //Configuracion de la ventana.
        ventana.verTablaProfesor().setModel(new ModeloTablaProfesor());
        ventana.verTablaAlumnos().setModel(new ModeloTablaAlumnos());
        ventana.setTitle(TITULO);
        ventana.setLocationRelativeTo(null);
        ventana.setResizable(false);
        ventana.setVisible(true);
    } 
    
    
    @Override
    public void btnNuevoProfesorClic(ActionEvent evt) {
       IControladorAMProfesor controladorDeAMProfesor = new ControladorAMProfesor(ventana);
    }

    @Override
    public void btnNuevoAlumnoClic(ActionEvent evt) {
        IControladorAMAlumno controladorDeAMAlumno=new ControladorAMAlumno(ventana);
    }

    @Override
    public void btnModificarProfesorClic(ActionEvent evt) {
        int filaSeleccionada= this.ventana.verTablaProfesor().getSelectedRow();
        ModeloTablaProfesor modelo = ( ModeloTablaProfesor)this.ventana.verTablaProfesor().getModel();        
        if(filaSeleccionada!=-1){
            Profesor unProfesor= modelo.verProfesor(filaSeleccionada);    
            IControladorAMProfesor controladorDeAMModificarProfesor= new ControladorAMModificarProfesor(ventana,unProfesor);   
        }
        
    }

    @Override
    public void btnModificarAlumnoClic(ActionEvent evt) {
        int filaSeleccionada= this.ventana.verTablaAlumnos().getSelectedRow();
        ModeloTablaAlumnos modelo = ( ModeloTablaAlumnos)this.ventana.verTablaAlumnos().getModel();        
        if(filaSeleccionada!=-1){
            Alumno unAlumno=modelo.verAlumno(filaSeleccionada);
            IControladorAMAlumno controladorDeAMModificarAlumno= new ControladorAMModificarAlumno(ventana,unAlumno);
        }
    }

    @Override
    public void btnBorrarProfesorClic(ActionEvent evt) {
        int filaSeleccionada= this.ventana.verTablaProfesor().getSelectedRow();
        ModeloTablaProfesor modelo = ( ModeloTablaProfesor)this.ventana.verTablaProfesor().getModel();        
        if(filaSeleccionada!=-1){
            Profesor unProfesor= modelo.verProfesor(filaSeleccionada);    
            int opcion = JOptionPane.showOptionDialog(null, IControladorTipos.CONFIRMACION, "Confirmación", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE, null,new Object[] {"Sí", "No"}, "No");
            if(opcion != 1){
                this.gestorDeAutores.borrarAutor(unProfesor);
                if(!this.gestorDeAutores.borrarAutor(unProfesor).equals(IGestorAutores.EXITO))
                    JOptionPane.showMessageDialog(null, this.gestorDeAutores.borrarAutor(unProfesor), "Error", JOptionPane.ERROR_MESSAGE);
            }   
        }
    }

    @Override
    public void btnBorrarAlumnoClic(ActionEvent evt) {
        int filaSeleccionada= this.ventana.verTablaAlumnos().getSelectedRow();
        ModeloTablaAlumnos modelo = ( ModeloTablaAlumnos)this.ventana.verTablaAlumnos().getModel();        
        if(filaSeleccionada!=-1){
            Alumno unAlumno= modelo.verAlumno(filaSeleccionada);    
            int opcion = JOptionPane.showOptionDialog(null, IControladorTipos.CONFIRMACION, "Confirmación", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE, null,new Object[] {"Sí", "No"}, "No");
            if(opcion != 1){
                this.gestorDeAutores.borrarAutor(unAlumno);
                if(!this.gestorDeAutores.borrarAutor(unAlumno).equals(IGestorAutores.EXITO))
                    JOptionPane.showMessageDialog(null, this.gestorDeAutores.borrarAutor(unAlumno), "Error", JOptionPane.ERROR_MESSAGE);
            }   
        }
    }

    @Override
    public void btnVolverClic(ActionEvent evt) {
        this.ventana.dispose();
    }

    @Override
    public void btnBuscarProfesorClic(ActionEvent evt) {
        String cadena = ventana.verCampoTextoProfesor();
        
        if(cadena.isEmpty())
            this.ventana.verTablaProfesor().setModel(new ModeloTablaProfesor());
        else 
            this.ventana.verTablaProfesor().setModel(new ModeloTablaProfesor(cadena));
    }

    @Override
    public void btnBuscarAlumnoClic(ActionEvent evt) {
        String cadena = ventana.verCampoTextoAlumno();
        
        if(cadena.isEmpty())
            this.ventana.verTablaAlumnos().setModel(new ModeloTablaAlumnos());
        else 
            this.ventana.verTablaAlumnos().setModel(new ModeloTablaAlumnos(cadena));
    }

    @Override
    public void ventanaObtenerFoco(WindowEvent evt) {
        if(gestorDeAutores.verProfesores().isEmpty()){
            ventana.verButtonBorrarProfesor().setEnabled(false);
            ventana.verButtonModificarProfesor().setEnabled(false);
        }else{
            ventana.verButtonBorrarProfesor().setEnabled(true);
            ventana.verButtonModificarProfesor().setEnabled(true);     
        }
        
        if(gestorDeAutores.verAlumnos().isEmpty()){
            ventana.verButtonBorrarAlumno().setEnabled(false);
            ventana.verButtonModificarAlumno().setEnabled(false);            
        }else{
            ventana.verButtonBorrarAlumno().setEnabled(true);
            ventana.verButtonModificarAlumno().setEnabled(true);            
        }
        this.ventana.verTablaAlumnos().setModel(new ModeloTablaAlumnos());
        this.ventana.verTablaProfesor().setModel(new ModeloTablaProfesor());
    }

    @Override
    public void txtApellidosProfesorPresionarTecla(KeyEvent evt) {
        char c = evt.getKeyChar();
        if (!Character.isLetter(c)) {
            switch(c) {
                case KeyEvent. VK_ENTER:
                    this.btnBuscarProfesorClic(null); 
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
    public void txtApellidosAlumnoPresionarTecla(KeyEvent evt) {
        char c = evt.getKeyChar();
        if (!Character.isLetter(c)) {
            switch(c) {
                case KeyEvent. VK_ENTER:
                    this.btnBuscarAlumnoClic(null); 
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
