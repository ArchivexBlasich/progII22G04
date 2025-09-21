
package lugares.modelos;

import interfaces.IGestorLugares;
import interfaces.IGestorPublicaciones;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import publicaciones.modelos.GestorPublicaciones;



public class GestorLugares implements IGestorLugares{
    private static GestorLugares gestor;
    private List<Lugar> listaLugares = new ArrayList<>();
    private GestorLugares(){
        
    }
    
    public static GestorLugares crear(){
        if(gestor == null)
            gestor = new GestorLugares();
        
        return gestor;
    }
    
    
    public String nuevoLugar(String nombre){
        if(nombre != null && !nombre.isEmpty()){
            Lugar nuevoLugar = new Lugar(nombre);
            if(!listaLugares.contains(nuevoLugar)){
                listaLugares.add(nuevoLugar);
                return EXITO;
            }
            else
                return LUGARES_DUPLICADOS;
        }
        else
            return ERROR_NOMBRE;
    }
    
    
    public List<Lugar> verLugares(){
        Collections.sort(listaLugares);
        return listaLugares;
    }
    
    
    public Lugar verLugar(String nombre){
        for(Lugar unLugar : listaLugares){
            if(unLugar.verNombre().equals(nombre))
                return unLugar;
        }
        
        return null;
    }

    @Override
    public String borrarLugar(Lugar lugar) {
        IGestorPublicaciones GestorDePublicaciones= GestorPublicaciones.crear();
        if(this.existeEsteLugar(lugar)){
            if(!GestorDePublicaciones.hayPublicacionesConEsteLugar(lugar)){
                this.listaLugares.remove(lugar);
                return EXITO;
            }else return  LUGAR_CON_PUBLICACION;
        }
        else
            return LUGAR_INEXISTENTE;
    }

    @Override
    public List<Lugar> buscarLugares(String nombre) {
        List<Lugar> coincidencia = new ArrayList<>();
        for(Lugar unLugar: this.listaLugares){
            if(unLugar.verNombre().trim().toLowerCase().contains(nombre.trim().toLowerCase())){
                coincidencia.add(unLugar);
            }
        }
        Collections.sort(coincidencia);
        return coincidencia;
    }

    @Override
    public boolean existeEsteLugar(Lugar lugar) {
        if (this.listaLugares.contains(lugar)) 
            return true;
        return false;
    }

    @Override
    public void mostrar(Comparator<Lugar> cmp) {
        if(!listaLugares.isEmpty()){
            Collections.sort(listaLugares, cmp);
            for(Lugar lugar : listaLugares)
                System.out.println("    -" + lugar);
        }
        else
            System.out.println("No hay ningun Lugar actualmente");

    }

    
    
}
