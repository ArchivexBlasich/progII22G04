
package lugares.modelos;

import java.util.Objects;

public class Lugar implements Comparable<Lugar>{
    
    private String nombre;

    public Lugar(String nombre) {
        this.nombre=nombre;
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
        hash = 53 * hash + Objects.hashCode(this.nombre);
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
        final Lugar other = (Lugar) obj;
        return Objects.equals(this.nombre, other.nombre);
    }

    @Override
    public int compareTo(Lugar o) {
        return this.nombre.toLowerCase().compareTo(o.nombre.toLowerCase());
    }
    
    
    
}
