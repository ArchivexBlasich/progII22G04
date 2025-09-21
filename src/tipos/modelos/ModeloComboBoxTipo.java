/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tipos.modelos;

import interfaces.IGestorTipos;
import javax.swing.DefaultComboBoxModel;
import tipos.modelos.GestorTipos;
import tipos.modelos.Tipo;

/**
 *
 * @author matia
 */
public class ModeloComboBoxTipo extends DefaultComboBoxModel{
    IGestorTipos gestorDeTipos= GestorTipos.crear();
    public ModeloComboBoxTipo() {
        for(Tipo tipo : gestorDeTipos.verTipos())
            this.addElement(tipo);
    }
    
    public Tipo obtenerTipo() {
        return (Tipo)this.getSelectedItem();
    }
    
    public void seleccionarTipo(Tipo tipo) {
        this.setSelectedItem(tipo);
    }
}
