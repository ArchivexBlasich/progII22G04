
package autores.modelos;

import tipos.modelos.*;
import java.util.Comparator;


public class OrdAutorAlfabApellido implements Comparator<Autor>{

    @Override
    public int compare(Autor o1, Autor o2) {
        return o1.verApellidos().compareTo(o2.verApellidos()) * (-1);
    }
    
}
