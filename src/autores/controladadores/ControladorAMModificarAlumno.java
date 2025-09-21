/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package autores.controladadores;

import autores.modelos.Alumno;
import autores.modelos.Autor;
import autores.modelos.GestorAutores;
import autores.modelos.ModeloTabla;
import autores.vistas.VentanaAMModificarAlumno;
import autores.vistas.VentanaAutores;
import interfaces.IControladorAMAlumno;
import interfaces.IGestorAutores;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.awt.event.WindowEvent;
import javax.swing.JOptionPane;

/**
 *
 * @author matia
 */
public class ControladorAMModificarAlumno implements IControladorAMAlumno{
    
    private VentanaAMModificarAlumno ventana;
    private IGestorAutores gestorDeAutores = GestorAutores.crear();
    private Autor unAutor;
    
    public ControladorAMModificarAlumno(VentanaAutores ventanaPadre,Autor unAutor){
        ventana= new VentanaAMModificarAlumno(ventanaPadre,this);  
        this.unAutor=unAutor;
        
        //Mostrar Datos
        Alumno unAlumno= (Alumno)unAutor;
        this.ventana.verCampoTextoDocumento().setText(Integer.toString(unAutor.verDni()));
        this.ventana.verCampoTextoApellidos().setText(unAutor.verApellidos());
        this.ventana.verCampoTextoNombres().setText(unAutor.verNombres());
        this.ventana.verCampoTextoCx().setText(unAlumno.verCx());
        this.ventana.verCampoTextoClave().setText(unAutor.verClave());
        this.ventana.verCampoTextoClaveRepetida().setText(unAutor.verClave());
        
        //Configuracion de la ventana.
        ventana.verTabla().setModel(new ModeloTabla(unAutor));
        ventana.setTitle(TITULO_MODIFICAR);
        ventana.setLocationRelativeTo(null);
        ventana.setResizable(false);
        ventana.verCampoTextoDocumento().setEditable(false);
        ventana.setVisible(true);       
    }
    
    
    @Override
    public void btnGuardarClic(ActionEvent evt) {
        //Datos para crear un profesor
        String Apellidos= this.ventana.verCampoTextoApellidos().getText().trim();
        String Nombres= this.ventana.verCampoTextoNombres().getText().trim();
        String CX= this.ventana.verCampoTextoCx().getText().trim();
        String Clave="";
        String ClaveRepetida="";
        char[] clave=this.ventana.verCampoTextoClave().getPassword();
        for(int i=0; i<clave.length;i++){
            Clave+=clave[i];
        }
        char[] claveRepetida=this.ventana.verCampoTextoClaveRepetida().getPassword();
        for(int i=0; i<claveRepetida.length;i++){
            ClaveRepetida+=claveRepetida[i];
        }
        
        //Crear profesor
        if(!this.gestorDeAutores.modificarAutor(this.unAutor, Apellidos, Nombres, CX, Clave, ClaveRepetida).equals(IGestorAutores.EXITO)){
           JOptionPane.showMessageDialog(null, this.gestorDeAutores.modificarAutor(this.unAutor, Apellidos, Nombres, CX, Clave, ClaveRepetida), "Error", JOptionPane.ERROR_MESSAGE);
        }
        this.ventana.dispose();
        
    }

    @Override
    public void btnCancelarClic(ActionEvent evt) {
        this.ventana.dispose();
    }

    @Override
    public void txtApellidosPresionarTecla(KeyEvent evt) {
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
    public void txtNombresPresionarTecla(KeyEvent evt) {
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
    public void txtDocumentoPresionarTecla(KeyEvent evt) {
        char c = evt.getKeyChar();
        if (!Character.isDigit(c)) {
            switch(c) {
                case KeyEvent. VK_ENTER:
                    break;
                case KeyEvent.VK_BACK_SPACE:
                case KeyEvent.VK_DELETE:
                    break;
                default:
                    evt.consume() ;
                    break;
            }
        }
    }

    @Override
    public void passClavePresionarTecla(KeyEvent evt) {
        char c = evt.getKeyChar();
        if (!Character.isLetter(c) && !Character.isDigit(c)) {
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
    public void passRepetirClavePresionarTecla(KeyEvent evt) {
        char c = evt.getKeyChar();
        if (!Character.isLetter(c) && !Character.isDigit(c)) {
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
        ventana.verTabla().setModel(new ModeloTabla(unAutor));
    }

    @Override
    public void txtCXPresionarTecla(KeyEvent evt) {
        char c = evt.getKeyChar();
        if (!Character.isDigit(c)) {
            switch(c) {
                case KeyEvent. VK_ENTER:
                    break;
                case KeyEvent.VK_BACK_SPACE:
                case KeyEvent.VK_DELETE:
                    break;
                default:
                    evt.consume() ;
                    break;
            }
        }
    }
    
    
}
