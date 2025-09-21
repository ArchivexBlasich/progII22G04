/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package principal.controladores;

import autores.controladadores.ControladorAutores;
import grupos.controladores.ControladorGrupos;
import interfaces.IControladorAutores;
import interfaces.IControladorGrupos;
import interfaces.IControladorPrincipal;
import interfaces.IControladorPublicaciones;
import salir.controlador.ControladorSalir;
import interfaces.IControladorTipos;
import java.awt.event.ActionEvent;
import principal.vistas.VistaPrincipal;
import publicaciones.controladores.ControladorPublicaciones;
import tipo.controladores.ControladorTipos;

/**
 *
 * @author matia
 */
public class ControladorVentanaPrincipal implements IControladorPrincipal {
    private static ControladorVentanaPrincipal controlador;
    private VistaPrincipal ventana;

    
    private ControladorVentanaPrincipal() {
        this.ventana= new VistaPrincipal(this);
        //Configuracion de la ventana.
        ventana.setLocationRelativeTo(null);     
        ventana.setTitle(TITULO);
        ventana.setResizable(false);
        ventana.setVisible(true);
    }
    
    public static ControladorVentanaPrincipal crear(){
        if(controlador == null)
            controlador = new ControladorVentanaPrincipal();
        return controlador;
    }


    @Override
    public void btnPalabrasClavesClic(ActionEvent evt) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void btnLugaresClic(ActionEvent evt) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void btnIdiomasClic(ActionEvent evt) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void btnTiposClic(ActionEvent evt) {
        IControladorTipos controladorDeTipos= new ControladorTipos(ventana);
    }

    @Override
    public void btnGruposClic(ActionEvent evt) {
        IControladorGrupos controladorDeGrupos = new ControladorGrupos(ventana);
    }

    @Override
    public void btnAutoresClic(ActionEvent evt) {
        IControladorAutores controladorDeAutores= new ControladorAutores(ventana);
    }

    @Override
    public void btnPublicacionesClic(ActionEvent evt) {
        IControladorPublicaciones controladorDePublicaciones = new ControladorPublicaciones(ventana);
    }

    @Override
    public void btnSalirClic(ActionEvent evt) {
       ControladorSalir controlSalir= ControladorSalir.crear();
       controlSalir.abrirVentanaSalir();
    }
    
    
    
}
