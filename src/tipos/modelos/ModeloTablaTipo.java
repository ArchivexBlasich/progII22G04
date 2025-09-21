
package tipos.modelos;

import interfaces.IGestorTipos;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;


public class ModeloTablaTipo extends AbstractTableModel{
    IGestorTipos gestorTipos= GestorTipos.crear();
    List<String> nombreColumna = new ArrayList<>();
    List<Tipo> listaTipos;

    public ModeloTablaTipo() {
        this.nombreColumna.add("NOMBRE");
        this.listaTipos= gestorTipos.verTipos();
    }
    
    public ModeloTablaTipo(String  nombre) {
        this.nombreColumna.add("NOMBRE");
        this.listaTipos = gestorTipos.buscarTipos(nombre);
    }
    
    
    @Override
    public int getRowCount() {
        return this.listaTipos.size();
    }

    @Override
    public int getColumnCount() {
        return this.nombreColumna.size();
    }

    @Override
    public Object getValueAt(int fila, int columna) {
        Tipo tipo = listaTipos.get(fila);
        return tipo.verNombre();
    }

    @Override
    public String getColumnName(int column) {
        return this.nombreColumna.get(column);
    }
    
    public Tipo verTipo(int filaSeleccionada){
        return listaTipos.get(filaSeleccionada);
    }
    
    
    

}
