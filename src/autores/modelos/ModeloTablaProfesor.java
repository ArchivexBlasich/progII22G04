/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package autores.modelos;

import autores.modelos.Autor;
import autores.modelos.GestorAutores;
import autores.modelos.Profesor;
import interfaces.IGestorAutores;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author matia
 */
public class ModeloTablaProfesor extends AbstractTableModel{
    IGestorAutores gestorDeAutores= GestorAutores.crear();
    List<String> nombreColumna = new ArrayList<>();
    List<Profesor> ListaDeProfesores;
    
    public ModeloTablaProfesor() {
        this.nombreColumna.add("DNI");
        this.nombreColumna.add("APELLIDOS");
        this.nombreColumna.add("NOMBRES");
        this.nombreColumna.add("CARGO");
        this.ListaDeProfesores= gestorDeAutores.verProfesores();
    }
    
    public ModeloTablaProfesor(String  nombre) {
        this.nombreColumna.add("DNI");
        this.nombreColumna.add("APELLIDOS");
        this.nombreColumna.add("NOMBRES");
        this.nombreColumna.add("CARGO");
        this.ListaDeProfesores = gestorDeAutores.buscarProfesores(nombre);
    }
    
    @Override
    public int getRowCount() {
        return this.ListaDeProfesores.size();
    }

    @Override
    public int getColumnCount() {
        return this.nombreColumna.size();
    }

    @Override
    public Object getValueAt(int fila, int columna) {
        Profesor profe= this.ListaDeProfesores.get(fila);
        switch (columna){
            case 0:
                return profe.verDni();
            case 1:
                return profe.verApellidos();
            case 2:
                return profe.verNombres();
            case 3:
                return profe.verCargo();
            default:
                return "Error";
        }
    }
    
    public String getColumnName(int column) {
        return this.nombreColumna.get(column);
    }
    
    public Profesor verProfesor(int filaSeleccionada){
        return this.ListaDeProfesores.get(filaSeleccionada);
    } 
    
}
