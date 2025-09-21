/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package publicaciones.modelos;

import java.util.Comparator;

/**
 *
 * @author matia
 */
public class OrdAlfabTituloInv implements Comparator<Publicacion>{

    @Override
    public int compare(Publicacion o1, Publicacion o2) {
        return o1.verTitulo().compareTo(o2.verTitulo())*(-1);
    }
    
    
}
