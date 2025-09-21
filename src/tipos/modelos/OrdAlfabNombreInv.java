
package tipos.modelos;

import java.util.Comparator;


public class OrdAlfabNombreInv implements Comparator<Tipo>{

    @Override
    public int compare(Tipo o1, Tipo o2) {
        return (o1.verNombre().compareTo(o2.verNombre()) * (-1));
    }

    
}
