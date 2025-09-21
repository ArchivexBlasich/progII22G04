/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lugares.modelos;

import interfaces.IGestorLugares;
import javax.swing.DefaultComboBoxModel;
import lugares.modelos.GestorLugares;
import lugares.modelos.Lugar;
import tipos.modelos.Tipo;

/**
 *
 * @author matia
 */
public class ModeloComboBoxLugar extends DefaultComboBoxModel{
    IGestorLugares gestorDeLugares= GestorLugares.crear();
    public ModeloComboBoxLugar() {
        for(Lugar unLugar : gestorDeLugares.verLugares())
            this.addElement(unLugar);
    }
    
    public Lugar obtenerLugar() {
        return (Lugar)this.getSelectedItem();
    }
    
    public void seleccionarLugar(Lugar unLugar) {
        this.setSelectedItem(unLugar);
    }
    
}
