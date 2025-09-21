
package grupos.modelos;

import autores.modelos.Autor;
import java.util.ArrayList;
import java.util.Objects;


public class Grupo implements Comparable<Grupo>{
    
    private String nombre;
    private String descripcion;
    private ArrayList<MiembroEnGrupo> listaMiembroEnGrupo = new ArrayList<>(); 

    public Grupo(String nombre, String descripcion) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        
    }

    

    public ArrayList<MiembroEnGrupo> verListaMiebroEnGrupo() {
        return listaMiembroEnGrupo;
    }

    public void asignarListaMiebroEnGrupo(ArrayList<MiembroEnGrupo> listaMiebroEnGrupo) {
        this.listaMiembroEnGrupo = listaMiebroEnGrupo;
    }


    public String verNombre() {
        return nombre;
    }

    public void asignarNombre(String nombre) {
        this.nombre = nombre;
    }

    public String verDescripcion() {
        return descripcion;
    }

    public void asignarDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    
    public void mostrar(){
        System.out.println("Nombre del grupo: "+ nombre+"\nDescripcion del grupo: "+ descripcion );
        if(this.tieneMiebros()){
            System.out.println("Miembros: ");
            for(MiembroEnGrupo m: listaMiembroEnGrupo )
                {
                System.out.println("   -" + m.verAutor().verApellidos()+", "+m.verAutor().verNombres() + ". Rol: " + m.verRol().verNombre());
                }
            }
        else
            System.out.println("El grupo no tiene miembros actualmente.\n");
        
        System.out.println();
    }
    
    
    public ArrayList<MiembroEnGrupo> verMiembros(){ //modificado
        return listaMiembroEnGrupo;
    }
    

        public void agregarMiembro(Autor autor, Rol rol){
        MiembroEnGrupo NuevoMiembro;
        if(this.esSuperAdministradores()){
            NuevoMiembro = new MiembroEnGrupo(autor ,this, rol.ADMINISTRADOR);
            if(!listaMiembroEnGrupo.contains(NuevoMiembro)){
                listaMiembroEnGrupo.add(NuevoMiembro);
                autor.agregarGrupo(this, rol.ADMINISTRADOR);  // a autor también se le agrega el grupo
            }
        }
        else{
            NuevoMiembro = new MiembroEnGrupo(autor, this, rol);
            if(!listaMiembroEnGrupo.contains(NuevoMiembro)){
                listaMiembroEnGrupo.add(NuevoMiembro);
                autor.agregarGrupo(this, rol);
            }
        }
    }
    
        
    public void quitarMiembro(Autor miembro){
        int PosArrayList = -1;
        for (int i = 0; i < listaMiembroEnGrupo.size(); i++)
        {
           if(listaMiembroEnGrupo.get(i).verAutor().equals(miembro)){ 
               PosArrayList = i;
               break;     
           }
        }
        if(PosArrayList == -1)
            return;
        else
            listaMiembroEnGrupo.remove(PosArrayList);
        
        // quito ahora la pertenencia del autor en el grupo)
        
        miembro.quitarGrupo(this);
    }
    
    boolean tieneMiebros(){
            return !this.listaMiembroEnGrupo.isEmpty();
    }
    
    public boolean esSuperAdministradores(){
        return this.verNombre().toLowerCase().equals("super administradores");
    }
    @Override
    public int hashCode() {
        int hash = 7;
        hash = 29 * hash + Objects.hashCode(this.nombre);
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
        final Grupo other = (Grupo) obj;
        return Objects.equals(this.nombre, other.nombre);
    }

    @Override
    public int compareTo(Grupo o) {
        return this.nombre.toLowerCase().compareTo(o.verNombre().toLowerCase());
    }
    
    
    
}
