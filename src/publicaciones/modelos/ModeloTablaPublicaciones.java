/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package publicaciones.modelos;

import autores.modelos.Alumno;
import interfaces.IGestorPublicaciones;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author matia
 */
public class ModeloTablaPublicaciones extends AbstractTableModel{
    IGestorPublicaciones gestorDePublicaciones= GestorPublicaciones.crear();
    List<String> nombreColumna = new ArrayList<>();
    List<Publicacion> ListaDePublicaciones;
    
    public ModeloTablaPublicaciones() {
        this.nombreColumna.add("TITULO");
        this.nombreColumna.add("AUTOR");
        this.nombreColumna.add("AÑO");
        this.ListaDePublicaciones = gestorDePublicaciones.verPublicaciones();
    }
    
    public ModeloTablaPublicaciones(String titulo) {
        this.nombreColumna.add("TITULO");
        this.nombreColumna.add("AUTOR");
        this.nombreColumna.add("AÑO");
        this.ListaDePublicaciones = gestorDePublicaciones.buscarPublicaciones(titulo);
    }
    
    @Override
    public int getRowCount() {
        return this.ListaDePublicaciones.size();
    }

    @Override
    public int getColumnCount() {
        return this.nombreColumna.size();
    }

    @Override
    public Object getValueAt(int fila, int columna) {
        Publicacion unaPublicacion= this.ListaDePublicaciones.get(fila);
        switch (columna){
            case 0:
                return unaPublicacion.verTitulo();
            case 1:
                return (unaPublicacion.verMiembrosEnGrupos().verAutor().verApellidos()+ ", "+unaPublicacion.verMiembrosEnGrupos().verAutor().verNombres());
            case 2:
                return unaPublicacion.verFechaPublicacion().getYear();
            default:
                return "Error";
        }
    }
    
    public String getColumnName(int column) {
        return this.nombreColumna.get(column);
    }
    
    public Publicacion verPublicacion(int filaSeleccionada){
        return this.ListaDePublicaciones.get(filaSeleccionada);
    }

}
