/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package grupos.modelos;

import autores.modelos.Autor;
import grupos.modelos.GestorGrupos;
import grupos.modelos.Grupo;
import grupos.modelos.MiembroEnGrupo;
import interfaces.IGestorGrupos;
import javax.swing.DefaultComboBoxModel;

/**
 *
 * @author matia
 */
public class ModeloComboBoxGrupo extends DefaultComboBoxModel {
    IGestorGrupos gestorDeGrupos= GestorGrupos.crear();
    public ModeloComboBoxGrupo(Autor unAutor){
    for(MiembroEnGrupo unMiembro : unAutor.verGrupos())
        this.addElement(unMiembro.verGrupo().verNombre());
    }
    
    public Grupo obtenerGrupo() {
        return gestorDeGrupos.verGrupo((String)this.getSelectedItem());
    }
    
    public void seleccionarGrupo(Grupo grupo) {
        this.setSelectedItem(grupo);
    }
}
