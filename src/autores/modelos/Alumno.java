
package autores.modelos;

import grupos.modelos.MiembroEnGrupo;
import java.util.Objects;


public class Alumno extends Autor{
    
    private String cx;

    public Alumno(int dni, String apellidos, String nombres, String clave, String cx) {
        super(dni, apellidos, nombres, clave);
        this.cx = cx;
    }

   
    
    @Override
    public void mostrar(){
       super.mostrar();
        System.out.println(". Cx: " + this.cx );
        if(!super.verGrupos().isEmpty()){
            System.out.println("\n--------Grupos---------");
            for(MiembroEnGrupo miembro: super.verGrupos()){
                System.out.println("Nombre: " + miembro.verGrupo().verNombre() +", Rol: " + miembro.verRol().verNombre() + ".\n" );
            }
        }else System.out.println("No pertenece a ningun grupo.\n");
        
    }


    public String verCx() {
        return cx;
    }

    public void asignarCx(String cx) {
        this.cx = cx;
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            if (obj instanceof Alumno) {
                Alumno other = (Alumno) obj;
                if (!this.cx.equals(other.cx)) {
                    return false;
                } else {
                    return true;
                }
            } else {
                return false;
            }
        }
        return true;
    }
           
   

    
    
    

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 31 * super.hashCode() + Objects.hashCode(this.cx);
        return hash;
    }


    
}
