
package grupos.modelos;

import autores.modelos.GestorAutores;
import interfaces.IControladorAMGrupo;
import interfaces.IGestorAutores;
import interfaces.IGestorGrupos;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;


public class ModeloTablaAutores extends AbstractTableModel{
    IGestorGrupos gestorGrupos = GestorGrupos.crear();
    List<String> nombreColumna = new ArrayList<>();
    List<MiembroEnGrupo> listaAutores;

    
    public ModeloTablaAutores(String  nombre) {
        this.nombreColumna.add("NOMBRE");
        this.nombreColumna.add("ROL");
        if(nombre != null)
            this.listaAutores = gestorGrupos.verGrupo(nombre).verMiembros();
    }
    
    
    
    @Override
    public int getRowCount() {
        if(this.listaAutores == null)
            return 0;
        else
            return this.listaAutores.size();
    }

    @Override
    public int getColumnCount() {
            return this.nombreColumna.size();
    }

    @Override
    public Object getValueAt(int fila, int columna) {
        MiembroEnGrupo unAutor = listaAutores.get(fila);
        switch (columna){
            case 0:
                return unAutor.verAutor();
            case 1:
                return unAutor.verRol().verNombre();
            default:
                return "Error";
        }
    }

    @Override
    public String getColumnName(int column) {
        return this.nombreColumna.get(column);
    }

    public List<MiembroEnGrupo> verListaAutores() {
        return listaAutores;
    }
    
    
    
    
    

}

