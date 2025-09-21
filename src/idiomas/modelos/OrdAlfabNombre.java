
package idiomas.modelos;

import tipos.modelos.*;
import java.util.Comparator;


public class OrdAlfabNombre implements Comparator<Idioma>{

    @Override
    public int compare(Idioma o1, Idioma o2) {
        return o1.verNombre().compareTo(o2.verNombre());
    }
    
}
