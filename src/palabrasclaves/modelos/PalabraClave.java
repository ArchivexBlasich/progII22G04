
package palabrasclaves.modelos;

import java.util.Objects;


public class PalabraClave implements Comparable<PalabraClave>{
    private String nombre;

    public PalabraClave(String nombre){
        this.nombre = nombre;        
    }  
    

    @Override
    public String toString() {
        return nombre;
    }

    public String verNombre() {
        return nombre;
    }

    public void asignarNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 41 * hash + Objects.hashCode(this.nombre);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final PalabraClave other = (PalabraClave) obj;
        return Objects.equals(this.nombre, other.nombre);
    }

    @Override
    public int compareTo(PalabraClave o) {
        return this.nombre.compareTo(o.nombre);
    }

    

    
}
