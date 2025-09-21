/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package autores.controladadores;

import autores.modelos.GestorAutores;
import autores.vistas.VentanaAMAlumno;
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
public class ControladorAMAlumno implements IControladorAMAlumno{
    private VentanaAMAlumno ventana;
    private IGestorAutores gestorDeAutores = GestorAutores.crear();
    
    public ControladorAMAlumno(VentanaAutores ventanaPadre){
        ventana= new VentanaAMAlumno(ventanaPadre,this);           
        //Configuracion de la ventana.
        ventana.setTitle(TITULO_NUEVO);
        ventana.setLocationRelativeTo(null);
        ventana.setResizable(false);
        ventana.setVisible(true);
    }

    @Override
    public void btnGuardarClic(ActionEvent evt) {
        //Datos para crear un profesor
        int dni;
        if(!this.ventana.verCampoTextoDocumento().isEmpty())
            dni= Integer.parseInt(this.ventana.verCampoTextoDocumento());
        else 
            dni = -1;
        String Apellidos= this.ventana.verCampoTextoApellidos();
        String Nombres= this.ventana.verCampoTextoNombres();
        String CX= this.ventana.verCampoTextoCX();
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
        
        //Crear Alumno
        if(!this.gestorDeAutores.nuevoAutor(dni, Apellidos, Nombres, CX, Clave, ClaveRepetida).equals(IGestorAutores.EXITO)){
           JOptionPane.showMessageDialog(null, this.gestorDeAutores.nuevoAutor(dni, Apellidos, Nombres, CX, Clave, ClaveRepetida), "Error", JOptionPane.ERROR_MESSAGE);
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
        //No es necesario.
    }
    
    
}
