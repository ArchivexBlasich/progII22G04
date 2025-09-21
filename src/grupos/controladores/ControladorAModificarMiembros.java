
package grupos.controladores;

import autores.modelos.Autor;
import autores.modelos.GestorAutores;
import grupos.modelos.GestorGrupos;
import grupos.modelos.MiembroEnGrupo;
import grupos.modelos.ModeloComboRol;
import grupos.modelos.ModeloTablaModificarMiembros;
import grupos.modelos.Rol;
import grupos.vistas.VentanaAModificarMiembros;
import interfaces.IControladorModificarMiembros;
import interfaces.IGestorAutores;
import interfaces.IGestorGrupos;
import java.awt.Dialog;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.List;
import javax.swing.DefaultCellEditor;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;




public class ControladorAModificarMiembros implements IControladorModificarMiembros{
    
    private VentanaAModificarMiembros ventana;
    private IGestorGrupos gestorDeGrupos = GestorGrupos.crear();
    private String nombreGrupo;
    
    public ControladorAModificarMiembros(Dialog ventanaPadre, String nombreGrupo) {
        ventana= new VentanaAModificarMiembros(ventanaPadre,this);
        this.nombreGrupo = nombreGrupo;
        
        this.ConfigurarTabla();
        this.seleccionaraAutoresExistentes();
    //        Configuracion de la ventana.
        ventana.setTitle(nombreGrupo + "- (ADMIN)");
        ventana.setLocationRelativeTo(null);
        ventana.setResizable(false);
        ventana.setVisible(true);
    } 
    
    @Override
    public void btnTodosClic(ActionEvent evt) {
        ModeloTablaModificarMiembros mtmm = (ModeloTablaModificarMiembros)ventana.verTablaAutores().getModel();
        ListSelectionModel modeloSeleccion = ventana.verTablaAutores().getSelectionModel();
        modeloSeleccion.addSelectionInterval(0, mtmm.getRowCount() - 1);

    }

    @Override
    public void btnNingunoClic(ActionEvent evt) {
        ModeloTablaModificarMiembros mtmm = (ModeloTablaModificarMiembros)ventana.verTablaAutores().getModel();
        ListSelectionModel modeloSeleccion = ventana.verTablaAutores().getSelectionModel();
        modeloSeleccion.clearSelection();
    }

    @Override
    public void btnAceptarClic(ActionEvent evt) {

        int opcionEscogida = JOptionPane.showOptionDialog(this.ventana, IControladorModificarMiembros.CONFIRMACION, "Advertencia",0, JOptionPane.WARNING_MESSAGE,null,new Object[] {"si","no"},"si");
        if (opcionEscogida == JOptionPane.YES_OPTION) {
            
            List<MiembroEnGrupo> listaParaAgregar = new ArrayList<>();
            List<MiembroEnGrupo> listaParaEliminar = new ArrayList<>();
            List<MiembroEnGrupo> listaAuxiliar = gestorDeGrupos.verGrupo(nombreGrupo).verListaMiebroEnGrupo();  // El motivo de esta lista, es poder eliminar este grupo a un posible autor que no fue seleccionado en la tabla, el cual pertenecia al grupo previamente
            int[] seleccionados = this.ventana.verTablaAutores().getSelectedRows();

            for (int fila : seleccionados) {
                MiembroEnGrupo miembroAux = new MiembroEnGrupo((Autor) this.ventana.verTablaAutores().getValueAt(fila, 0), gestorDeGrupos.verGrupo(this.ventana.getTitle()), (Rol) this.ventana.verTablaAutores().getValueAt(fila, 1));
                listaParaAgregar.add(miembroAux);
            }
            
            for(MiembroEnGrupo MiembroAux : listaAuxiliar){
                if(!listaParaAgregar.contains(MiembroAux)){
                    listaParaEliminar.add(MiembroAux);
                }
            }
            gestorDeGrupos.quitarMiembros(gestorDeGrupos.verGrupo(nombreGrupo), listaParaEliminar);
            gestorDeGrupos.agregarMiembros(gestorDeGrupos.verGrupo(nombreGrupo), listaParaAgregar);
            
            
            this.ventana.dispose();
        }  
    }

    @Override
    public void btnCancelarClic(ActionEvent evt) {
        this.ventana.dispose();
    }
    
    private void seleccionaraAutoresExistentes() {
        ListSelectionModel modeloSeleccion = this.ventana.verTablaAutores().getSelectionModel();
        ModeloTablaModificarMiembros mtmm = (ModeloTablaModificarMiembros)this.ventana.verTablaAutores().getModel();
        IGestorGrupos gestorGrupos = GestorGrupos.crear();
        for(MiembroEnGrupo unMiembroGrupo : gestorGrupos.verGrupo(nombreGrupo).verMiembros()) {
            for(int fila = 0; fila < mtmm.getRowCount(); fila++) {
                Autor unAutor = mtmm.verAutor(fila);
                if (unMiembroGrupo.verAutor().equals(unAutor)) {
                    modeloSeleccion.addSelectionInterval(fila, fila);
                    break;
                }
            }
        }
    }
    
    private void ConfigurarTabla() {
        this.ventana.verTablaAutores().setModel(new ModeloTablaModificarMiembros());
        this.ventana.verTablaAutores().setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        JComboBox comboRol = new JComboBox();
        comboRol.setModel(new ModeloComboRol());
        this.ventana.verTablaAutores().getColumnModel().getColumn(1).setCellEditor(new DefaultCellEditor(comboRol));
    }
    
    
    
}
