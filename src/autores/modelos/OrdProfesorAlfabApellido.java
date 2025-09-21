
package autores.modelos;

import tipos.modelos.*;
import java.util.Comparator;


public class OrdProfesorAlfabApellido implements Comparator<Profesor>{

    @Override
    public int compare(Profesor o1, Profesor o2) {
        return o1.verApellidos().compareTo(o2.verApellidos()) * (-1);
    }
    
}
