/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package palabrasclaves.modelos;

import java.util.Comparator;

/**
 *
 * @author matia
 */
public class OrdAlfabNombreInv implements Comparator<PalabraClave>{
    @Override
    public int compare(PalabraClave o1, PalabraClave o2) {
        return o1.verNombre().compareTo(o2.verNombre())*(-1);
    }
    
}
