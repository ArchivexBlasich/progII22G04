
package grupos.modelos;


public enum Rol {
    ADMINISTRADOR("Administrador"),
    COLABORADOR("Colaborador");
    
    
    private String nombre;

    
    private Rol(String nombre) {
        this.nombre = nombre;
    }

    public String verNombre() {
        return nombre;
    }
    
    
    
    
}