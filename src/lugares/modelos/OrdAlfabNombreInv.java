
package lugares.modelos;

import tipos.modelos.*;
import java.util.Comparator;


public class OrdAlfabNombreInv implements Comparator<Lugar>{

    @Override
    public int compare(Lugar o1, Lugar o2) {
        return (o1.verNombre().compareTo(o2.verNombre()) * (-1));
    }

    
}
