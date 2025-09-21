/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package palabrasclaves.modelos;

import autores.modelos.Autor;
import interfaces.IGestorPalabrasClaves;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import palabrasclaves.modelos.GestorPalabrasClaves;
import palabrasclaves.modelos.PalabraClave;

/**
 *
 * @author matia
 */
public class ModeloTablaPalabrasClaves extends AbstractTableModel {
    IGestorPalabrasClaves gestorDePalabrasClaves= GestorPalabrasClaves.crear();
    List<String> nombreColumna = new ArrayList<>();
    List<PalabraClave> ListaDePalabrasClaves;

    public ModeloTablaPalabrasClaves() {
        this.nombreColumna.add("NOMBRE");
        this.ListaDePalabrasClaves = gestorDePalabrasClaves.verPalabrasClaves();
    }
    
    @Override
    public int getRowCount() {
        return this.ListaDePalabrasClaves.size();
    }

    @Override
    public int getColumnCount() {
        return this.nombreColumna.size();
    }

    @Override
    public Object getValueAt(int fila, int columna) {
        return this.ListaDePalabrasClaves.get(fila).verNombre();
    }
    
    public String getColumnName(int column) {
        return this.nombreColumna.get(column);
    }
    
    public PalabraClave verPalabraClave(int filaSeleccionada){
        return this.ListaDePalabrasClaves.get(filaSeleccionada);
    } 
}
