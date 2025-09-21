/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package autores.modelos;

import grupos.modelos.GestorGrupos;
import grupos.modelos.MiembroEnGrupo;
import interfaces.IGestorGrupos;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author matia
 */
public class ModeloTabla extends AbstractTableModel {
    IGestorGrupos gestorDeGrupos= GestorGrupos.crear();
    List<String> nombreColumna = new ArrayList<>();
    List<MiembroEnGrupo> ListaDeMiembroEnGrupo;

    public ModeloTabla(Autor unAutor) {
        this.nombreColumna.add("NOMBRE");
        this.nombreColumna.add("ROL");
        this.ListaDeMiembroEnGrupo = unAutor.verGrupos();
    }
    
    @Override
    public int getRowCount() {
        return this.ListaDeMiembroEnGrupo.size();
    }

    @Override
    public int getColumnCount() {
        return this.nombreColumna.size();
    }

    @Override
    public Object getValueAt(int fila, int columna) {
        Autor unAutor= this.ListaDeMiembroEnGrupo.get(fila).verAutor();
        switch (columna){
            case 0:
                return this.ListaDeMiembroEnGrupo.get(fila).verGrupo().verNombre();
            case 1:
                return this.ListaDeMiembroEnGrupo.get(fila).verRol().verNombre();
            default:
                return "Error";
        }
    }
    
    public String getColumnName(int column) {
        return this.nombreColumna.get(column);
    }
        
}
