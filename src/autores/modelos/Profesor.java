
package autores.modelos;

import grupos.modelos.Grupo;
import grupos.modelos.MiembroEnGrupo;
import java.util.ArrayList;


public class Profesor extends Autor{
    

    private Cargo cargo;

    public Profesor(int dni, String apellidos, String nombres, String clave, Cargo cargo)
    {
        super(dni, apellidos, nombres, clave);
        this.cargo=cargo;
    }
    
    
    @Override
    public void mostrar(){
        super.mostrar();
        System.out.println(". Cargo: " + this.cargo.verNombre());
        if(!super.verGrupos().isEmpty()){
            System.out.println("\n--------Grupos---------");
            for(MiembroEnGrupo miembro: super.verGrupos()){
                System.out.println("Nombre: " + miembro.verGrupo().verNombre() +", Rol: " + miembro.verRol().verNombre() + ".\n" );
            }
        }else System.out.println("No pertenece a ningun grupo.\n");
        
    }

    public Cargo verCargo() {
        return cargo;
    }

    public void asignarCargo(Cargo cargo) {
        this.cargo = cargo;
    }
    
    
    

    }



    
    
    

