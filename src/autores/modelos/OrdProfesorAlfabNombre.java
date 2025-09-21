
package autores.modelos;

import tipos.modelos.*;
import java.util.Comparator;


public class OrdProfesorAlfabNombre implements Comparator<Profesor>{

    @Override
    public int compare(Profesor o1,Profesor o2) {
        return o1.verNombres().compareTo(o2.verNombres());
    }
    
}
