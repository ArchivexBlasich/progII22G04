/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package idiomas.modelos;

import idiomas.modelos.GestorIdiomas;
import idiomas.modelos.Idioma;
import interfaces.IGestorIdiomas;
import javax.swing.DefaultComboBoxModel;

/**
 *
 * @author matia
 */
public class ModeloComboBoxIdioma extends DefaultComboBoxModel {
    IGestorIdiomas gestorDeIdiomas= GestorIdiomas.crear();
    public ModeloComboBoxIdioma() {
        for(Idioma unIdioma : gestorDeIdiomas.verIdiomas())
            this.addElement(unIdioma);
    }
    
    public Idioma obtenerIdioma() {
        return (Idioma)this.getSelectedItem();
    }
    
    public void seleccionarIdioma(Idioma unIdioma) {
        this.setSelectedItem(unIdioma);
    }
    
}
