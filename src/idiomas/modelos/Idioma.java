
package idiomas.modelos;

import java.util.Objects;


public class Idioma implements Comparable<Idioma>{
    
    private String nombre;

    public Idioma(String nombre) {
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
        hash = 89 * hash + Objects.hashCode(this.nombre);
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
        final Idioma other = (Idioma) obj;
        return Objects.equals(this.nombre, other.nombre);
    }

    @Override
    public int compareTo(Idioma o) {
        return this.nombre.compareTo(o.nombre);
    }
    
    
    
    
}
