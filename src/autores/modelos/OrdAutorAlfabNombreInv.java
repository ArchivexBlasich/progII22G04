
package autores.modelos;

import tipos.modelos.*;
import java.util.Comparator;


public class OrdAutorAlfabNombreInv implements Comparator<Autor>{

    @Override
    public int compare(Autor o1, Autor o2) {
        return (o1.verNombres().compareTo(o2.verNombres()) * (-1));
    }

    
}
