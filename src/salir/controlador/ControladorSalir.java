/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package salir.controlador;

import salir.vista.VistaSalir;
import interfaces.IControladorSalir;
import java.awt.event.ActionEvent;

/**
 *
 * @author matia
 */
public class ControladorSalir implements IControladorSalir {
    private static ControladorSalir controlador;
    private VistaSalir ventana;
    
    
    private ControladorSalir(){
        
    }
    
    public static ControladorSalir crear(){
        if(controlador == null)
            controlador = new ControladorSalir();
        return controlador;
    }

    @Override
    public void btnAceptar(ActionEvent evt) {
        this.ventana.dispose();
        System.exit(0);
    }

    @Override
    public void btnCancelar(ActionEvent evt) {
        this.ventana.dispose();
    }
    
    public void abrirVentanaSalir(){
        ventana = new VistaSalir(null,this);
        //Configuracion de la ventana.
        ventana.setResizable(false);
        ventana.setTitle("Salir");
        ventana.setLocationRelativeTo(null);
        ventana.setVisible(true);
        

    }
    
}
