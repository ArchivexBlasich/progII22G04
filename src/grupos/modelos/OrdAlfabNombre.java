
package grupos.modelos;

import tipos.modelos.*;
import java.util.Comparator;


public class OrdAlfabNombre implements Comparator<Grupo>{

    @Override
    public int compare(Grupo o1, Grupo o2) {
        return o1.verNombre().compareTo(o2.verNombre());
    }
    
}
