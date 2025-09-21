
package grupos.modelos;

import interfaces.IGestorGrupos;
import interfaces.IGestorTipos;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import tipos.modelos.GestorTipos;
import tipos.modelos.Tipo;



public class ModeloTablaGrupos extends AbstractTableModel{
    IGestorGrupos gestorGrupos = GestorGrupos.crear();
    List<String> nombreColumna = new ArrayList<>();
    List<Grupo> listaGrupos;

    public ModeloTablaGrupos() {
        this.nombreColumna.add("NOMBRE");
        this.nombreColumna.add("ROL");
        this.listaGrupos= gestorGrupos.verGrupos();
    }
    
    public ModeloTablaGrupos(String  nombre) {
        this.nombreColumna.add("NOMBRE");
        this.nombreColumna.add("DESCRIPCION");
        this.listaGrupos = gestorGrupos.buscarGrupos(nombre);
    }
    
    
    
    @Override
    public int getRowCount() {
        return this.listaGrupos.size();
    }

    @Override
    public int getColumnCount() {
        return this.nombreColumna.size();
    }

    @Override
    public Object getValueAt(int fila, int columna) {
        Grupo ungrupo = listaGrupos.get(fila);
        switch (columna){
            case 0:
                return ungrupo.verNombre();
            case 1:
                return ungrupo.verDescripcion();
            default:
                return "Error";
        }
    }

    @Override
    public String getColumnName(int column) {
        return this.nombreColumna.get(column);
    }
    
    public Grupo verTipo(int filaSeleccionada){
        return listaGrupos.get(filaSeleccionada);
    }
    
    
    public Grupo verGrupo(int filaSeleccionada){
        return listaGrupos.get(filaSeleccionada);
    }
    

}

