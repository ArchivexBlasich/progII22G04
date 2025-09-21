
package autores.modelos;

import tipos.modelos.*;
import java.util.Comparator;


public class OrdAlumnoAlfabApellido implements Comparator<Alumno>{

    @Override
    public int compare(Alumno o1, Alumno o2) {
        return o1.verApellidos().compareTo(o2.verApellidos()) * (-1);
    }
    
}
