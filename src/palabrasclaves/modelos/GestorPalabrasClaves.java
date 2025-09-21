
package palabrasclaves.modelos;

import interfaces.IGestorPalabrasClaves;
import interfaces.IGestorPublicaciones;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import publicaciones.modelos.GestorPublicaciones;


public class GestorPalabrasClaves implements IGestorPalabrasClaves{
    private static GestorPalabrasClaves gestor;
    private List<PalabraClave> listaPalabrasClaves = new ArrayList<>();
//    private IGestorPublicaciones GestorDePublicaciones = GestorPublicaciones.crear();
    
    private GestorPalabrasClaves(){
        
    }
    
    public static GestorPalabrasClaves crear(){
        if(gestor == null)
            gestor = new GestorPalabrasClaves();
        
        return gestor;
    }
    
    public String nuevaPalabraClave(String nombre){
        if(nombre != null && !nombre.isEmpty()){
            PalabraClave newKeyWord = new PalabraClave(nombre);
            if(!listaPalabrasClaves.contains(newKeyWord)){
                listaPalabrasClaves.add(newKeyWord);
                return EXITO;
            }
            else
                return PALABRAS_CLAVES_DUPLICADAS;          
        }
        else
            return ERROR_NOMBRE;
        
    }
    
    public List<PalabraClave> verPalabrasClaves(){
        Collections.sort(listaPalabrasClaves);
        return listaPalabrasClaves;
    }
    public PalabraClave verPalabraClave(String nombre){
        for(PalabraClave keyWord : listaPalabrasClaves){
            if(keyWord.verNombre().equals(nombre)){
                return keyWord;
            }
        }
        return null;
    }

    @Override
    public String borrarPalabraClave(PalabraClave palabraClave) {
        IGestorPublicaciones GestorDePublicaciones = GestorPublicaciones.crear();
        if(this.existeEstaPalabraClave(palabraClave)){
            if(!GestorDePublicaciones.hayPublicacionesConEstaPalabraClave(palabraClave)){
                this.listaPalabrasClaves.remove(palabraClave);
                return EXITO;
            }
            else
                return PALABRA_CLAVE_CON_PUBLICACION;
        }
        else
            return PALABRA_CLAVE_INEXISTENTE;
    }

    @Override
    public List<PalabraClave> buscarPalabrasClaves(String nombre) {
       List<PalabraClave> lista = new ArrayList<>();
       for(PalabraClave pc : this.listaPalabrasClaves){
            if(pc.verNombre().trim().toLowerCase().contains(nombre.trim().toLowerCase())){
               lista.add(pc);
            }
       }
       
       Collections.sort(lista);
       return lista;     
    }

    @Override
    public boolean existeEstaPalabraClave(PalabraClave palabraClave) {
        if(listaPalabrasClaves.contains(palabraClave))
            return true;
        else
            return false;        
    }

    @Override
    public void mostrar(Comparator<PalabraClave> cmp) {
        if(!this.listaPalabrasClaves.isEmpty()){
            Collections.sort(listaPalabrasClaves, cmp);
            for(PalabraClave pb : listaPalabrasClaves)
                System.out.println("    -" + pb);
        }
        else
            System.out.println("No hay ninguna Palabra clave actualmente");
    }
    
    
    
    
    
    
}
