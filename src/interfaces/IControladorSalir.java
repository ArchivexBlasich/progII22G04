/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interfaces;

import java.awt.event.ActionEvent;

/**
 *
 * @author Fabricio
 */
public interface IControladorSalir {
    public static final String TITULO = "Salir";
     
    public void btnAceptar(ActionEvent evt);
    public void btnCancelar(ActionEvent evt);
}
