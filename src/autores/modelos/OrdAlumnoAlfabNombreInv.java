
package autores.modelos;

import tipos.modelos.*;
import java.util.Comparator;


public class OrdAlumnoAlfabNombreInv implements Comparator<Alumno>{

    @Override
    public int compare(Alumno o1, Alumno o2) {
        return (o1.verNombres().compareTo(o2.verNombres()) * (-1));
    }

    
}
