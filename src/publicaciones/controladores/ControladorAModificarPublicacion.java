/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package publicaciones.controladores;



import grupos.modelos.ModeloComboBoxGrupo;
import tipos.modelos.ModeloComboBoxTipo;
import autores.modelos.Autor;
import com.toedter.calendar.JDateChooser;
import grupos.modelos.Grupo;
import grupos.modelos.MiembroEnGrupo;
import idiomas.modelos.Idioma;
import static interfaces.IControladorAMProfesor.TITULO_NUEVO;
import interfaces.IControladorAMPublicacion;
import interfaces.IControladorPrincipal;
import interfaces.IGestorPalabrasClaves;
import interfaces.IGestorPublicaciones;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.io.File;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;
import javax.swing.UIManager;
import lugares.modelos.Lugar;
import palabrasclaves.modelos.PalabraClave;
import publicaciones.modelos.GestorPublicaciones;
import idiomas.modelos.ModeloComboBoxIdioma;
import java.util.GregorianCalendar;
import lugares.modelos.ModeloComboBoxLugar;
import palabrasclaves.modelos.GestorPalabrasClaves;
import palabrasclaves.modelos.ModeloTablaPalabrasClaves;
import publicaciones.modelos.Publicacion;
import publicaciones.vista.VentanaAMPublicacion;
import publicaciones.vista.VentanaPublicaciones;
import tipos.modelos.Tipo;

/**
 *
 * @author matia
 */
public class ControladorAModificarPublicacion implements IControladorAMPublicacion{
    private VentanaAMPublicacion ventana;
    private IGestorPublicaciones gestorDePublicaciones = GestorPublicaciones.crear();
//    private IGestorGrupos gestorDeGrupo= IGestorGrupos.crear()

    private Autor unAutor;
    private Publicacion publicacion;
    
    public ControladorAModificarPublicacion(VentanaPublicaciones ventanaPadre,Autor unAutor,Publicacion publicacion){
        
        ventana= new VentanaAMPublicacion(ventanaPadre,this);
        this.unAutor = unAutor;
        this.publicacion = publicacion;
        //Configuracion de la ventana.
        ventana.verTxtCampoTextoTitulo().setEnabled(false); 
        ventana.verTxtCampoTextoTitulo().setText(publicacion.verTitulo());
        ventana.verTxtCampoTextoResumen().setText(publicacion.verResumen());
        ventana.verTxtCampoTextoEnlace().setText(publicacion.verEnlace());
        
                
        ventana.verComboBoxGrupo().setModel(new ModeloComboBoxGrupo(unAutor));
        ventana.verComboBoxTipo().setModel(new ModeloComboBoxTipo());
        ventana.verComboBoxIdioma().setModel(new ModeloComboBoxIdioma());
        ventana.verComboBoxLugar().setModel(new ModeloComboBoxLugar());
        ventana.verComboBoxGrupo().setSelectedItem(publicacion.verMiembrosEnGrupos().verGrupo());
        ventana.verComboBoxIdioma().setSelectedItem(publicacion.verIdioma());
        ventana.verComboBoxLugar().setSelectedItem(publicacion.verLugar());
        ventana.verComboBoxTipo().setSelectedItem(publicacion.verTipo());
        
        ventana.verTablaPalabrasClaves().setModel(new ModeloTablaPalabrasClaves());
        ventana.verTablaPalabrasClaves().setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        this.seleccionarPalabrasClaves();
        GregorianCalendar f;
        f = GregorianCalendar.from(publicacion.verFechaPublicacion().atStartOfDay(ZoneId.systemDefault()));
        ventana.verFecha().setCalendar(f);
        ventana.setTitle(TITULO_NUEVO);
        ventana.setLocationRelativeTo(null);
        ventana.setResizable(false);
        ventana.setVisible(true);
        
    }

    @Override
    public void btnGuardarClic(ActionEvent evt) {
        List<PalabraClave> listaDePalabrasClaves=new ArrayList<>();
        MiembroEnGrupo unMiembroEnGrupo=null;
        Tipo unTipo= ((ModeloComboBoxTipo)this.ventana.verComboBoxTipo().getModel()).obtenerTipo();
        Idioma unIdioma= ((ModeloComboBoxIdioma)this.ventana.verComboBoxIdioma().getModel()).obtenerIdioma();
        Lugar unLugar= ((ModeloComboBoxLugar)this.ventana.verComboBoxLugar().getModel()).obtenerLugar();
        String Enlace=this.ventana.verCampoTextoEnlace();
        String Resumen=this.ventana.verCampoTextoResumen();
        
        //MiembroEnGrupo
        Grupo unGrupo= ((ModeloComboBoxGrupo)this.ventana.verComboBoxGrupo().getModel()).obtenerGrupo();
        for(MiembroEnGrupo miembroEnGrupo:this.unAutor.verGrupos()){
            if(miembroEnGrupo.verGrupo().equals(unGrupo)){
                unMiembroEnGrupo=miembroEnGrupo;
                break;
            }
        }
        
        LocalDate f=null;
        try{
            f = this.ventana.verFecha().getCalendar().getTime().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        }catch(NullPointerException e){
            f=null;
        }
        
        //Palabras Claves
        int[] filasSelecionadas = this.ventana.verTablaPalabrasClaves().getSelectedRows();
        for (int fila : filasSelecionadas) {
            PalabraClave palabraClaveAux = new PalabraClave((String)this.ventana.verTablaPalabrasClaves().getValueAt(fila, 0));
            listaDePalabrasClaves.add(palabraClaveAux);
        }
        
        //Crear publicacion
        String resultado = this.gestorDePublicaciones.modificarPublicacion(this.publicacion, unMiembroEnGrupo, f, unTipo, unIdioma, unLugar, listaDePalabrasClaves, Enlace, Resumen);
        System.out.println(resultado);
        if(!resultado.equals(IGestorPublicaciones.EXITO)){
           JOptionPane.showMessageDialog(null, resultado, "Error", JOptionPane.ERROR_MESSAGE);
        }
        this.ventana.dispose();
        
    }

    @Override
    public void btnCancelarClic(ActionEvent evt) {
        this.ventana.dispose();
    }

    @Override
    public void txtTituloPresionarTecla(KeyEvent evt) {
        char c = evt.getKeyChar();
        if (!Character.isLetter(c) && !Character.isDigit(c)) {
            switch(c) {
                case KeyEvent. VK_ENTER:
                    break;
                case KeyEvent.VK_BACK_SPACE:
                case KeyEvent.VK_DELETE:
                case KeyEvent.VK_SPACE:
                    break;
                default:
                    evt.consume() ;
                    break;
            }
        }
    }

    @Override
    public void btnTodasLasPalabrasClavesClic(ActionEvent evt) {
        ModeloTablaPalabrasClaves mtpc = (ModeloTablaPalabrasClaves)this.ventana.verTablaPalabrasClaves().getModel();
        ListSelectionModel modeloSeleccion = this.ventana.verTablaPalabrasClaves().getSelectionModel();
        modeloSeleccion.addSelectionInterval(0, mtpc.getRowCount() - 1);
    }

    @Override
    public void btnNingunaPalabraClaveClic(ActionEvent evt) {
        ListSelectionModel modeloSeleccion = this.ventana.verTablaPalabrasClaves().getSelectionModel();
        modeloSeleccion.clearSelection();
    }

    @Override
    public void btnAbrirClic(ActionEvent evt) {
        //Se ponen en español los nombres de los botones de la ventana de diálogo
        UIManager.put("FileChooser.openButtonText","Abrir");
        UIManager.put("FileChooser.openButtonToolTipText", "Abrir");
        UIManager.put("FileChooser.cancelButtonText","Cancelar");
        UIManager.put("FileChooser.cancelButtonToolTipText", "Cancelar");
        UIManager.put("FileChooser.lookInLabelText", "Buscar en:");
        UIManager.put("FileChooser.fileNameLabelText", "Archivo:");
        UIManager.put("FileChooser.filesOfTypeLabelText", "Archivos del tipo:");
        UIManager.put("FileChooser.upFolderToolTipText", "Subir un nivel");
        UIManager.put("FileChooser.homeFolderToolTipText", "Inicio");
        UIManager.put("FileChooser.newFolderToolTipText", "Carpeta nueva");
        UIManager.put("FileChooser.listViewButtonToolTipText", "Lista");
        UIManager.put("FileChooser.detailsViewButtonToolTipText", "Detalles");
        
        JFileChooser selector = new JFileChooser();
        selector.setCurrentDirectory(new File(System.getProperty("user.home")));
        //se establece la carpeta personal del usuario para empezar la búsqueda
        selector.setDialogTitle(IControladorPrincipal.TITULO);
        selector.setAcceptAllFileFilterUsed(false); //no se muestra el filtro de todos los archivos
        
        int resultado = selector.showOpenDialog(null);
        
        if (resultado == JFileChooser.APPROVE_OPTION) { //se selecciona un archivo
            File selectedFile = selector.getSelectedFile();
            this.ventana.verTxtEnlace().setText(selectedFile.getAbsolutePath());
        } 
    }
    
    
    private void seleccionarPalabrasClaves(){
        ListSelectionModel modeloSeleccion = this.ventana.verTablaPalabrasClaves().getSelectionModel();
        ModeloTablaPalabrasClaves mt = (ModeloTablaPalabrasClaves)this.ventana.verTablaPalabrasClaves().getModel();
        for(PalabraClave palabraClave : this.publicacion.verListaPalabraClaves()) {
            for(int fila = 0; fila < mt.getRowCount(); fila++) {
                PalabraClave pc = mt.verPalabraClave(fila);
                if (palabraClave.equals(pc)) {
                    modeloSeleccion.addSelectionInterval(fila, fila);
                    break;
                }
            }
        }
    }
 
}
