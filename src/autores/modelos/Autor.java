
package autores.modelos;

import grupos.modelos.Grupo;
import grupos.modelos.MiembroEnGrupo;
import grupos.modelos.Rol;
import java.util.ArrayList;


public abstract class Autor implements Comparable<Autor> {
    
    private int dni;
    private String apellidos;
    private String nombres;
    private String clave;
    private ArrayList<MiembroEnGrupo> listaMiembroEnGrupo = new ArrayList<>();

    
    public Autor(int dni, String apellidos, String nombres, String clave)
    {
        this.dni = dni;
        this.apellidos = apellidos;
        this.nombres = nombres;
        this.clave = clave;
    }

     
    
    public int verDni()
    {
        return dni;
    }

    public void asignarDni(int dni)
    {
        this.dni = dni;
    }

    public String verApellidos()
    {
        return apellidos;
    }

    public void asignarApellidos(String apellidos)
    {
        this.apellidos = apellidos;
    }

    public String verNombres()
    {
        return nombres;
    }

    public void asignarNombres(String nombres)
    {
        this.nombres = nombres;
    }

    public String verClave() {
        return clave;
    }

    public void asignarClave(String clave)
    {
        this.clave = clave;
    }
    

    public void asignarMiembroEnGrupo(ArrayList<MiembroEnGrupo> miembroEnGrupo) {
        this.listaMiembroEnGrupo = miembroEnGrupo;
    }
    
    
    public ArrayList<MiembroEnGrupo> verGrupos(){ //verMiembroEnGrupo hace lo mismo
        return this.listaMiembroEnGrupo;
    }
    
    public void agregarGrupo(Grupo grupo, Rol rol)
    {
        MiembroEnGrupo NuevoMiembro = new MiembroEnGrupo(this, grupo, rol);
        if(!listaMiembroEnGrupo.contains(NuevoMiembro)){
            listaMiembroEnGrupo.add(NuevoMiembro);
            grupo.agregarMiembro(this, rol);
        }
    }
    
    
    public void quitarGrupo(Grupo grupo){
        
        int PosArrayList = -1;
        for (int i = 0; i < listaMiembroEnGrupo.size(); i++)
        {
            if(listaMiembroEnGrupo.get(i).verGrupo().equals(grupo)){
                PosArrayList = i;
                break;
            }
        }
        
        if(PosArrayList == -1)
            return;
        else
            listaMiembroEnGrupo.remove(PosArrayList);
        
        // quito ahora la pertenencia del autor en el grupo)
        
        grupo.quitarMiembro(this);
    }
    
    
    public void mostrar()
    {
        System.out.print("[" + this.dni + "] " + this.apellidos + ", " + this.nombres);
        
        
    }

    public boolean esSuperAdministrador()
    {
        for(MiembroEnGrupo miembro: listaMiembroEnGrupo){
            if(miembro.verGrupo().esSuperAdministradores()){
            return true;
            }
          }  
        return false;
    }   

    @Override
    public String toString() {
        return "[" + this.dni + "] " + this.apellidos + ", " + this.nombres;
    }
    
    
    
    @Override
    public int hashCode() {
        int hash = 5;
        hash = 97 * hash + this.dni;
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (this.getClass().getSuperclass() != obj.getClass().getSuperclass())
            return false;
        final Autor other = (Autor) obj;
        return this.dni == other.dni;
    }

    @Override
    public int compareTo(Autor o) {
        return (this.apellidos+this.nombres).trim().toLowerCase().compareTo((o.apellidos+o.nombres).trim().toLowerCase());
    }
    
    
    }

