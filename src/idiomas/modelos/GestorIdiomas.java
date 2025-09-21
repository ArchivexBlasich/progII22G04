/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package idiomas.modelos;

import interfaces.IGestorIdiomas;
import interfaces.IGestorPublicaciones;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import publicaciones.modelos.GestorPublicaciones;

/**
 *
 * @author Matias
 */
public class GestorIdiomas implements IGestorIdiomas {
    private static GestorIdiomas gestor;
    private List<Idioma> listaDeIdiomas = new ArrayList<>();
 
    
    
    private GestorIdiomas() {
    }
    
    public static GestorIdiomas crear() {
        if (gestor == null)
            gestor = new GestorIdiomas();
        return gestor;
}
    @Override
    public String nuevoIdioma(String nombre) {
        if(nombre!=null){
            if(!nombre.isEmpty()){
                Idioma unIdioma = new Idioma(nombre);
                if(!listaDeIdiomas.contains(unIdioma)){
                    listaDeIdiomas.add(unIdioma);
                    return IGestorIdiomas.EXITO;
                }
                else 
                    return IDIOMAS_DUPLICADOS;
                }
        }
        return  ERROR_NOMBRE;
        }

    @Override
    public List<Idioma> verIdiomas() {
        Collections.sort(listaDeIdiomas);
        return listaDeIdiomas;
    }

    @Override
    public Idioma verIdioma(String nombre) {
        for (Idioma unIdioma: listaDeIdiomas){
            if(unIdioma.verNombre().equals(nombre))
                return unIdioma;
        }
        return null;
    }

    @Override
    public String borrarIdioma(Idioma idioma){
        IGestorPublicaciones GestorDePublicaciones = GestorPublicaciones.crear();
        if(this.existeEsteIdioma(idioma)){
            if(!GestorDePublicaciones.hayPublicacionesConEsteIdioma(idioma)){
                this.listaDeIdiomas.remove(idioma);
                return EXITO;
            }
            else
                return IDIOMA_CON_PUBLICACION;
        }
        else
            return IDIOMA_INEXISTENTE;
    }

    @Override
    public List<Idioma> buscarIdiomas(String nombre) {
        List<Idioma> lista = new ArrayList<>();
        for(Idioma idioma : this.listaDeIdiomas){
            if(idioma.verNombre().trim().toLowerCase().contains(nombre.trim().toLowerCase()))
                lista.add(idioma);
        }
        
        Collections.sort(lista);
        return lista;
    }

    @Override
    public boolean existeEsteIdioma(Idioma idioma) {
        if(this.listaDeIdiomas.contains(idioma))
            return true;
        else
            return false;
    }

    @Override
    public void mostrar(Comparator<Idioma> cmp) {
        if(!this.listaDeIdiomas.isEmpty()){
            Collections.sort(listaDeIdiomas, cmp);
            for(Idioma idioma : listaDeIdiomas)
                System.out.println("    -" + idioma);
        }
        else
            System.out.println("No hay ningun idioma actualmente");

    }
    
    
    
    
}
