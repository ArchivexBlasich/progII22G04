
package autores.modelos;

import tipos.modelos.*;
import java.util.Comparator;


public class OrdAlumnoDni implements Comparator<Alumno>{

    @Override
    public int compare(Alumno o1, Alumno o2) {
        return o1.verDni() - o2.verDni();
    }
    
}
