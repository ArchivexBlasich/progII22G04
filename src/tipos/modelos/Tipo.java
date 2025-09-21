
package tipos.modelos;

import java.util.Objects;


public class Tipo implements Comparable<Tipo>{
    
    
    private String nombre;

    public Tipo(String nombre) {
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
    
    public void mostrar(){
        System.out.println("Tipo de publicación: " + nombre);
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 43 * hash + Objects.hashCode(this.nombre);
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
        final Tipo other = (Tipo) obj;
        return Objects.equals(this.nombre, other.nombre);
    }

    @Override
    public int compareTo(Tipo t) {
        return this.nombre.toLowerCase().compareTo(t.verNombre().toLowerCase());
    }
    
    
}
