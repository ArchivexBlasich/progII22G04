/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package autores.modelos;

import autores.modelos.Alumno;
import autores.modelos.GestorAutores;
import interfaces.IGestorAutores;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author matia
 */
public class ModeloTablaAlumnos extends AbstractTableModel{
    IGestorAutores gestorDeAutores= GestorAutores.crear();
    List<String> nombreColumna = new ArrayList<>();
    List<Alumno> ListaDeAlumnos;
    
    public ModeloTablaAlumnos() {
        this.nombreColumna.add("DNI");
        this.nombreColumna.add("APELLIDOS");
        this.nombreColumna.add("NOMBRES");
        this.nombreColumna.add("CX");
        this.ListaDeAlumnos = ListaDeAlumnos;
        this.ListaDeAlumnos= gestorDeAutores.verAlumnos();
    }
    
    public ModeloTablaAlumnos(String  nombre) {
        this.nombreColumna.add("DNI");
        this.nombreColumna.add("APELLIDOS");
        this.nombreColumna.add("NOMBRES");
        this.nombreColumna.add("CX");
        this.ListaDeAlumnos = ListaDeAlumnos;
        this.ListaDeAlumnos = gestorDeAutores.buscarAlumnos(nombre);
    }
    
    @Override
    public int getRowCount() {
        return this.ListaDeAlumnos.size();
    }

    @Override
    public int getColumnCount() {
        return this.nombreColumna.size();
    }

    @Override
    public Object getValueAt(int fila, int columna) {
        Alumno unAlumno= this.ListaDeAlumnos.get(fila);
        switch (columna){
            case 0:
                return unAlumno.verDni();
            case 1:
                return unAlumno.verApellidos();
            case 2:
                return unAlumno.verNombres();
            case 3:
                return unAlumno.verCx();
            default:
                return "Error";
        }
    }
    
    public String getColumnName(int column) {
        return this.nombreColumna.get(column);
    }
    
    public Alumno verAlumno(int filaSeleccionada){
        return this.ListaDeAlumnos.get(filaSeleccionada);
    }
}
