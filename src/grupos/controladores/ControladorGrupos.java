
package grupos.controladores;

import grupos.modelos.GestorGrupos;
import grupos.modelos.Grupo;
import grupos.modelos.ModeloTablaGrupos;
import grupos.vistas.VentanaGrupos;
import interfaces.IControladorAMGrupo;
import interfaces.IControladorGrupos;
import interfaces.IGestorAutores;
import interfaces.IGestorGrupos;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.awt.event.WindowEvent;
import javax.swing.JOptionPane;
import principal.vistas.VistaPrincipal;


public class ControladorGrupos implements IControladorGrupos{
    
    private VentanaGrupos ventana;
    private IGestorGrupos gestorDeGrupos = GestorGrupos.crear();
    
    public ControladorGrupos(VistaPrincipal ventanaPadre) {
        ventana= new VentanaGrupos(ventanaPadre,this);

        //Boton borrar bloqueado
        if(gestorDeGrupos.verGrupos().isEmpty()){
            ventana.verButtonBorrar().setEnabled(false);
            ventana.verButtonModificar().setEnabled(false);
        }
        else{
            ventana.verButtonBorrar().setEnabled(true);
            ventana.verButtonModificar().setEnabled(true);
        }

//        Configuracion de la ventana.
        ventana.verTablaGrupos().setModel(new ModeloTablaGrupos());
        ventana.setTitle(TITULO);
        ventana.setLocationRelativeTo(null);
        ventana.setResizable(false);
        ventana.setVisible(true);
    } 
    
    

    @Override
    public void btnNuevoClic(ActionEvent evt) {
        IControladorAMGrupo ventanaNuevoGrupo = new ControladorAMGrupo(ventana);
    }

    @Override
    public void btnModificarClic(ActionEvent evt) {
        int filaSeleccionada= this.ventana.verTablaGrupos().getSelectedRow();
        ModeloTablaGrupos modelo = (ModeloTablaGrupos)this.ventana.verTablaGrupos().getModel();        
        if(filaSeleccionada!=-1){
            String nombreGrupo = modelo.verGrupo(filaSeleccionada).verNombre(); 
            IControladorAMGrupo ventanaNuevoGrupo = new ControladorAModificarGrupo(ventana,nombreGrupo);
        }
    }
    
     @Override
    public void btnBorrarClic(ActionEvent evt) {
        int filaSeleccionada= this.ventana.verTablaGrupos().getSelectedRow();
        ModeloTablaGrupos modelo = (ModeloTablaGrupos)this.ventana.verTablaGrupos().getModel();        
        if(filaSeleccionada!=-1){
            Grupo grupo = modelo.verTipo(filaSeleccionada);
            int opcion = JOptionPane.showOptionDialog(null, IControladorGrupos.CONFIRMACION, "Ventana Borrar", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE, null,new Object[] {"Sí", "No"}, "No");
            if(opcion != 1){
                String resultado = gestorDeGrupos.borrarGrupo(grupo);
                if(!resultado.equals(IGestorAutores.EXITO))
                    JOptionPane.showMessageDialog(null, resultado, "Error", JOptionPane.ERROR_MESSAGE);
            
            }
                
        }
    }

    @Override
    public void btnVolverClic(ActionEvent evt) {
        this.ventana.dispose();
    }

    @Override
    public void btnBuscarClic(ActionEvent evt) {
        String cadena = ventana.verCampoTexto();
        
        if(cadena.isEmpty())
            this.ventana.verTablaGrupos().setModel(new ModeloTablaGrupos());
        else 
            this.ventana.verTablaGrupos().setModel(new ModeloTablaGrupos(cadena));
    }

    @Override
    public void ventanaObtenerFoco(WindowEvent evt) {
        if(gestorDeGrupos.verGrupos().isEmpty()){
            ventana.verButtonBorrar().setEnabled(false);
            ventana.verButtonModificar().setEnabled(false);
        }
        else{
            ventana.verButtonBorrar().setEnabled(true);
            ventana.verButtonModificar().setEnabled(true);
        }
        this.ventana.verTablaGrupos().setModel(new ModeloTablaGrupos());
    }

    @Override
    public void txtNombrePresionarTecla(KeyEvent evt) {
        char c = evt.getKeyChar();
        if (!Character.isLetter(c)) {
            switch(c) {
                case KeyEvent. VK_ENTER:
                    this.btnBuscarClic(null); 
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

    
}
