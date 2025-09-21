
package autores.modelos;

import tipos.modelos.*;
import java.util.Comparator;


public class OrdProfesorDni implements Comparator<Profesor>{

    @Override
    public int compare(Profesor o1, Profesor o2) {
        return o1.verDni() - o2.verDni();
    }
    
}
