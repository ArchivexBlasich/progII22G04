
package grupos.modelos;


import autores.modelos.Autor;
import autores.modelos.Profesor;
import java.util.Objects;


public class MiembroEnGrupo {
    private Rol rol;
    private Autor autor;
    private Grupo grupo;

    public MiembroEnGrupo(Autor autor, Grupo grupo, Rol rol) {
        this.rol = rol;
        this.autor = autor;
        this.grupo = grupo;
    }



    
    public Rol verRol() {
        return rol;
    }

    public void asignarRol(Rol rol) {
        this.rol = rol;
    }

    public Autor verAutor() {
        return autor;
    }

    public void asignarAutor(Autor autor) {
        this.autor = autor;
    }



    public Grupo verGrupo() {
        return grupo;
    }

    public void asignarGrupo(Grupo grupo) {
        this.grupo = grupo;
    }


    

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 53 * hash + Objects.hashCode(this.autor);
        hash = 53 * hash + Objects.hashCode(this.grupo);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
        {
            return true;
        }
        if (obj == null)
        {
            return false;
        }
        if (getClass() != obj.getClass())
        {
            return false;
        }
        final MiembroEnGrupo other = (MiembroEnGrupo) obj;
        if (!Objects.equals(this.autor, other.autor))
        {
            return false;
        }
        return Objects.equals(this.grupo, other.grupo);
    }
   
}
